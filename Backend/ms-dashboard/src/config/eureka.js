const { Eureka } = require('eureka-js-client');
const env = require('./env');

// Enregistre ce service Node.js dans Eureka : la Gateway le trouve alors via lb://ms-dashboard,
// exactement comme les microservices Spring Boot.
function registerWithEureka() {
  const client = new Eureka({
    instance: {
      app: env.appName,
      instanceId: `${env.hostName}:${env.appName}:${env.port}`,
      hostName: env.hostName,
      ipAddr: env.hostName,
      vipAddress: env.appName,
      statusPageUrl: `http://${env.hostName}:${env.port}/actuator/health`,
      healthCheckUrl: `http://${env.hostName}:${env.port}/actuator/health`,
      port: { $: env.port, '@enabled': true },
      dataCenterInfo: {
        '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
        name: 'MyOwn',
      },
    },
    eureka: {
      host: env.eurekaHost,
      port: env.eurekaPort,
      servicePath: '/eureka/apps/',
      maxRetries: 10,
      requestRetryDelay: 3000,
    },
  });
  client.start((err) => {
    if (err) console.error('[eureka] enregistrement échoué :', err.message);
    else console.log('[eureka] ms-dashboard enregistré');
  });
  return client;
}

module.exports = { registerWithEureka };
