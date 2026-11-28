// Table de routage des événements : clé de routage RabbitMQ -> variation des compteurs.
// RÈGLE D'ÉQUIPE : chaque membre ajoute ici les événements de SON microservice.
const HANDLERS = {
  // MS1 Signalement — Sameh
  'incident.created':        { source: 'ms-signalement',  inc: { openIncidents: 1 } },
  'incident.resolved':       { source: 'ms-signalement',  inc: { openIncidents: -1 } },
  // MS2 Bénévoles — Arij
  'volunteer.available':     { source: 'ms-benevoles',    inc: { availableVolunteers: 1 } },
  'volunteer.unavailable':   { source: 'ms-benevoles',    inc: { availableVolunteers: -1 } },
  // MS3 Missions — Anas
  'mission.assigned':        { source: 'ms-missions',     inc: { activeMissions: 1 } },
  'mission.completed':       { source: 'ms-missions',     inc: { activeMissions: -1 } },
  // MS4 Ressources — Moncef
  'resource.stock.low':      { source: 'ms-ressources',   inc: { lowStockResources: 1 } },
  'resource.stock.restored': { source: 'ms-ressources',   inc: { lowStockResources: -1 } },
  // MS5 Localisation — Youssef
  'notification.sent':       { source: 'ms-localisation', inc: { notificationsSent: 1 } },
};

module.exports = HANDLERS;
