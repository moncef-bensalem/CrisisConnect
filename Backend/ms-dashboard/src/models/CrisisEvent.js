const mongoose = require('mongoose');

// Un document par événement reçu d'un microservice : c'est le fil d'activité de la crise.
const crisisEventSchema = new mongoose.Schema({
  type: { type: String, required: true, index: true },   // ex. incident.created
  source: { type: String, required: true },              // ex. ms-signalement
  payload: { type: mongoose.Schema.Types.Mixed },        // contenu envoyé par le service
  receivedAt: { type: Date, default: Date.now, index: true },
});

module.exports = mongoose.model('CrisisEvent', crisisEventSchema);
