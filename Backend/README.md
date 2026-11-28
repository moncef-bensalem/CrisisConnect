# Backend — CrisisConnect

Spring Boot 3.3 · Java 17 · Spring Cloud 2023.0 — et un service commun en **Node.js 20** (`ms-dashboard`)

| Module | Port | Rôle | Base | Responsable |
|---|---|---|---|---|
| `eureka-server` | 8761 | Registre des services | — | Sameh |
| `api-gateway` | 8080 | Point d'entrée unique, routage, validation JWT Keycloak | — | Arij |
| `ms-signalement` (MS1) | 8081 | Besoins signalés par les citoyens, statut des incidents | H2 | Sameh |
| `ms-benevoles` (MS2) | 8082 | Profils, compétences, disponibilité | H2 | Arij |
| `ms-missions` (MS3) | 8083 | Création des missions et affectation | H2 | Anas |
| `ms-ressources` (MS4) | 8084 | Eau, abris, véhicules : stocks et réservations | MySQL | Moncef |
| `ms-localisation` (MS5) | 8085 | Positions GPS, bénévoles proches, notifications | MongoDB | Youssef |
| `ms-dashboard` (MS6, **Node.js**) | 8086 | Tableau de bord de crise : agrège les événements de tous les services | MongoDB | **Toute l'équipe** |

Infrastructure (Docker Compose) : MySQL 8 (3306), MongoDB 7 (27017), RabbitMQ (5672 / console 15672), Keycloak (8180).

## Lancer en local

```bash
# 1. Infrastructure seule
docker compose up -d mysql mongodb rabbitmq keycloak

# 2. Dans cet ordre, depuis chaque dossier
mvn spring-boot:run      # eureka-server, puis api-gateway, puis les ms-* Java
npm install && npm start # ms-dashboard (Node.js)
```

Ou tout d'un coup :

```bash
for d in eureka-server api-gateway ms-signalement ms-benevoles ms-missions ms-ressources ms-localisation; do (cd $d && mvn -q clean package -DskipTests); done
docker compose up --build
```

Tableau Eureka : http://localhost:8761 — toutes les API : `http://localhost:8080/api/...`

## Communication

- **Synchrone (OpenFeign)** — MS3 → MS5 (`/api/locations/nearby`), MS3 → MS2 (`/api/volunteers/{id}`), MS3 → MS4 (`/api/resources/{id}/reserve`). Clients dans `ms-missions/.../client/`.
- **Asynchrone (RabbitMQ)** — exchange topic `crisis.events` : `incident.created` (MS1 → MS3), `mission.assigned` (MS3 → MS5). MS6 s'abonne à **tous** les événements (`#`) pour le tableau de bord. Prévu en séance 8.

## État à la séance 4

Squelettes de départ : entités, repositories et contrôleurs qui respectent les contrats d'API. Restent à faire : la logique d'affectation, RabbitMQ, la sécurité par rôle et les tests (voir le planning dans le README principal).
