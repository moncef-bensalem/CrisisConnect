const express = require('express');
const mongoose = require('mongoose');
const env = require('./config/env');
const { registerWithEureka } = require('./config/eureka');
const { startConsumer } = require('./messaging/consumer');
const dashboardRoutes = require('./routes/dashboard');

const app = express();
app.use(express.json());

// Même chemin que Spring Boot Actuator : Eureka et Docker peuvent vérifier la santé du service.
app.get('/actuator/health', (req, res) => {
  res.json({ status: mongoose.connection.readyState === 1 ? 'UP' : 'DOWN' });
});
app.use('/api/dashboard', dashboardRoutes);

app.use((err, req, res, next) => {
  console.error(err);
  res.status(500).json({ error: 'Erreur interne du tableau de bord' });
});

async function main() {
  await mongoose.connect(env.mongoUri);
  console.log('[mongodb] connecté à dashboarddb');
  app.listen(env.port, () => console.log(`[http] ms-dashboard sur le port ${env.port}`));
  registerWithEureka();
  // RabbitMQ peut démarrer après nous dans Docker Compose : on réessaie toutes les 5 s.
  const connect = () => startConsumer().catch((err) => {
    console.error('[rabbitmq] indisponible, nouvel essai dans 5 s :', err.message);
    setTimeout(connect, 5000);
  });
  connect();
}

main().catch((err) => {
  console.error('Démarrage impossible :', err);
  process.exit(1);
});
