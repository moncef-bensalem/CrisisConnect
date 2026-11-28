# MS6 Tableau de bord de crise — service commun (Node.js)

Service **partagé par les 5 membres** et écrit dans un **autre langage** (JavaScript / Node.js 20) que les microservices Spring Boot.
Il prouve que l'architecture est **polyglotte** : un service Node s'enregistre dans le même Eureka, passe par la même Gateway et lit le même RabbitMQ.

| | |
|---|---|
| Langage | Node.js 20 · Express 4 |
| Base | MongoDB (`dashboarddb`) via Mongoose |
| Messagerie | RabbitMQ (`amqplib`) — abonné à **tous** les événements de l'exchange `crisis.events` |
| Découverte | Eureka (`eureka-js-client`) — nom `ms-dashboard` |
| Port | 8086 (via la Gateway : `/api/dashboard/**`) |

## Endpoints

| Méthode | Chemin | Rôle |
|---|---|---|
| GET | `/api/dashboard/stats` | Compteurs : incidents ouverts, bénévoles disponibles, missions actives, ressources en rupture, notifications |
| GET | `/api/dashboard/events?type=&limit=` | Fil d'activité de la crise |
| GET | `/api/dashboard/events/by-source` | Nombre d'événements par microservice |
| GET | `/actuator/health` | Santé du service (même chemin que Spring Actuator) |

## Pourquoi c'est un travail commun

Chaque membre :
1. publie les événements de **son** microservice sur `crisis.events` (côté Java, `RabbitTemplate`) ;
2. ajoute leur traitement dans `src/handlers/index.js` ;
3. ajoute sa carte (son widget) dans l'écran Angular `/dashboard`.

| Membre | Événements publiés |
|---|---|
| Sameh (MS1) | `incident.created`, `incident.resolved` |
| Arij (MS2) | `volunteer.available`, `volunteer.unavailable` |
| Anas (MS3) | `mission.assigned`, `mission.completed` |
| Moncef (MS4) | `resource.stock.low`, `resource.stock.restored` |
| Youssef (MS5) | `notification.sent` |

## Lancer

```bash
npm install
npm run dev          # nécessite MongoDB, RabbitMQ et Eureka (docker compose up -d mongodb rabbitmq eureka-server)
```

Test rapide sans les autres services : publier un message depuis la console RabbitMQ (http://localhost:15672, exchange `crisis.events`, clé `incident.created`, contenu `{"id":1}`), puis `GET http://localhost:8080/api/dashboard/stats`.
