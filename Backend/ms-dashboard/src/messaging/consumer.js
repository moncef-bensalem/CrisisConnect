const amqp = require('amqplib');
const env = require('../config/env');
const HANDLERS = require('../handlers');
const CrisisEvent = require('../models/CrisisEvent');
const Stats = require('../models/Stats');

// S'abonne à TOUS les événements de l'exchange "crisis.events" (clé "#").
async function startConsumer() {
  const connection = await amqp.connect(env.rabbitUrl);
  const channel = await connection.createChannel();
  await channel.assertExchange(env.exchange, 'topic', { durable: true });
  const { queue } = await channel.assertQueue(env.queue, { durable: true });
  await channel.bindQueue(queue, env.exchange, '#');

  channel.consume(queue, async (msg) => {
    if (!msg) return;
    const type = msg.fields.routingKey;
    try {
      const payload = JSON.parse(msg.content.toString());
      const handler = HANDLERS[type];
      await CrisisEvent.create({ type, source: handler ? handler.source : 'inconnu', payload });
      if (handler) {
        await Stats.updateOne(
          { _id: 'global' },
          { $inc: handler.inc, $set: { updatedAt: new Date() } },
          { upsert: true },
        );
      }
      channel.ack(msg);
    } catch (err) {
      console.error(`[rabbitmq] message ${type} rejeté :`, err.message);
      channel.nack(msg, false, false); // pas de remise en file : évite une boucle infinie
    }
  });
  console.log(`[rabbitmq] écoute de ${env.exchange} (#)`);
}

module.exports = { startConsumer };
