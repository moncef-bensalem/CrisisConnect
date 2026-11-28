const mongoose = require('mongoose');

// Compteurs agrégés (un seul document "global") mis à jour à chaque événement.
const statsSchema = new mongoose.Schema({
  _id: { type: String, default: 'global' },
  openIncidents: { type: Number, default: 0 },       // alimenté par MS1
  availableVolunteers: { type: Number, default: 0 }, // alimenté par MS2
  activeMissions: { type: Number, default: 0 },      // alimenté par MS3
  lowStockResources: { type: Number, default: 0 },   // alimenté par MS4
  notificationsSent: { type: Number, default: 0 },   // alimenté par MS5
  updatedAt: { type: Date, default: Date.now },
});

module.exports = mongoose.model('Stats', statsSchema);
