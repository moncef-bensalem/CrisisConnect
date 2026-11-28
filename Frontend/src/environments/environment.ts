export const environment = {
  // Toutes les requêtes passent par la Spring Cloud Gateway
  apiUrl: 'http://localhost:8080/api',
  keycloak: { url: 'http://localhost:8180', realm: 'crisisconnect', clientId: 'crisisconnect-front' }
};
