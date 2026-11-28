// Configuration lue depuis les variables d'environnement (mêmes noms que les services Java)
module.exports = {
  port: Number(process.env.PORT || 8086),
  appName: 'ms-dashboard',
  hostName: process.env.HOSTNAME_EUREKA || 'localhost',
  eurekaHost: process.env.EUREKA_HOST || 'localhost',
  eurekaPort: Number(process.env.EUREKA_PORT || 8761),
  mongoUri: `mongodb://${process.env.MONGO_HOST || 'localhost'}:27017/dashboarddb`,
  rabbitUrl: `amqp://${process.env.RABBITMQ_HOST || 'localhost'}:5672`,
  exchange: 'crisis.events', // exchange "topic" partagé par les 6 services
  queue: 'dashboard.events',
};
