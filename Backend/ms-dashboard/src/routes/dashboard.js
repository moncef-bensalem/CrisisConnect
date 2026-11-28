const express = require('express');
const CrisisEvent = require('../models/CrisisEvent');
const Stats = require('../models/Stats');

const router = express.Router();

// GET /api/dashboard/stats — compteurs globaux de la crise
router.get('/stats', async (req, res, next) => {
  try {
    const stats = (await Stats.findById('global').lean()) || { _id: 'global' };
    res.json(stats);
  } catch (err) { next(err); }
});

// GET /api/dashboard/events?type=&limit= — fil d'activité (le plus récent d'abord)
router.get('/events', async (req, res, next) => {
  try {
    const limit = Math.min(Number(req.query.limit) || 50, 200);
    const filter = req.query.type ? { type: req.query.type } : {};
    res.json(await CrisisEvent.find(filter).sort({ receivedAt: -1 }).limit(limit).lean());
  } catch (err) { next(err); }
});

// GET /api/dashboard/events/by-source — nombre d'événements par microservice
router.get('/events/by-source', async (req, res, next) => {
  try {
    res.json(await CrisisEvent.aggregate([
      { $group: { _id: '$source', count: { $sum: 1 } } },
      { $sort: { count: -1 } },
    ]));
  } catch (err) { next(err); }
});

module.exports = router;
