# CrisisConnect

> Plateforme de coordination de bénévoles en situation d'urgence (inondations, incendies).
> Projet final du module **MT-41 Applications Web Distribuées** · ESPRIT · 2026-2027 · Équipe **Micro Mafia**

![Architecture globale](Documentation/Diagrams/architecture-globale.png)

## 1. Idée et problématique

Lors d'une inondation ou d'un incendie, les demandes d'aide arrivent de partout (téléphone, réseaux sociaux), les bénévoles se déplacent sans coordination et personne ne sait quelles ressources restent disponibles.

**CrisisConnect** automatise le cycle : le citoyen **signale** un besoin → le système **crée** une mission → il **affecte** les bénévoles les plus proches qui ont la bonne compétence → il **suit** les ressources réservées (eau, abris, véhicules) et **notifie** les bénévoles.

## 2. Principales fonctionnalités

| Acteur | Fonctionnalités |
|---|---|
| Citoyen sinistré | Signaler un besoin (type, description, position, nombre de personnes), suivre son statut |
| Bénévole | Gérer son profil et ses compétences, indiquer sa disponibilité, partager sa position GPS, consulter ses missions et notifications |
| Coordinateur | Créer des missions, affecter les bénévoles proches et compétents, réserver des ressources |
| Administrateur | Gérer les stocks (eau, abris, véhicules), les utilisateurs et les rôles |

Diagramme : [`cas-utilisation.png`](Documentation/Diagrams/cas-utilisation.png)

## 3. Architecture globale

- **Frontend Angular** → appelle uniquement la **Spring Cloud Gateway** (`:8080`).
- **Keycloak** authentifie les utilisateurs et émet un JWT ; la Gateway le vérifie.
- **Eureka** : chaque service s'y enregistre, la Gateway route en `lb://nom-du-service`.
- **5 microservices Spring Boot** + **1 service commun en Node.js** (MS6), **une base par service**.
- Communication **synchrone** (OpenFeign) et **asynchrone** (RabbitMQ).
- L'ensemble démarre avec **Docker Compose**.

## 4. Microservices et responsabilités

| Service | Port | Responsabilité | Base |
|---|---|---|---|
| MS1 Signalement | 8081 | Besoins signalés par les citoyens, statut des incidents | H2 |
| MS2 Bénévoles | 8082 | Profils, compétences, disponibilité | H2 |
| MS3 Missions | 8083 | Création des missions et affectation (orchestrateur) | H2 |
| MS4 Ressources | 8084 | Eau, abris, véhicules : stocks et réservations | MySQL |
| MS5 Localisation | 8085 | Positions GPS, bénévoles proches (requête géospatiale), notifications | MongoDB |
| **MS6 Tableau de bord** (Node.js, commun) | 8086 | Agrège les événements de tous les services : compteurs de crise et fil d'activité | MongoDB |
| Eureka Server | 8761 | Registre des services | — |
| API Gateway | 8080 | Point d'entrée unique, routage, CORS, validation JWT | — |

### Contrats d'API (via la Gateway)

| Service | Endpoints |
|---|---|
| MS1 | `POST /api/incidents` · `GET /api/incidents?status=` · `PATCH /api/incidents/{id}/status` |
| MS2 | `POST /api/volunteers` · `GET /api/volunteers?skill=` · `PUT /api/volunteers/{id}/availability` |
| MS3 | `POST /api/missions` · `GET /api/missions/{id}` · `POST /api/missions/{id}/assign` |
| MS4 | `GET /api/resources` · `PUT /api/resources/{id}/stock` · `POST /api/resources/{id}/reserve` |
| MS5 | `PUT /api/locations/{volunteerId}` · `GET /api/locations/nearby` · `GET /api/notifications/{userId}` |
| MS6 | `GET /api/dashboard/stats` · `GET /api/dashboard/events?type=` · `GET /api/dashboard/events/by-source` |

### Communication

| Type | Flux | Pourquoi |
|---|---|---|
| Synchrone (OpenFeign) | MS3 → MS5 (bénévoles proches), MS3 → MS2 (compétences), MS3 → MS4 (réservation) | MS3 a besoin de la réponse pour décider |
| Asynchrone (RabbitMQ, exchange topic `crisis.events`) | `incident.created` MS1 → MS3, `mission.assigned` MS3 → MS5, **tous les événements → MS6** | Le citoyen n'attend pas ; les messages survivent à l'arrêt d'un service |

### MS6 — le service commun, dans un autre langage

MS6 est écrit en **Node.js 20 (Express, Mongoose, amqplib)**, pas en Java. Il s'enregistre dans le même Eureka (`eureka-js-client`), passe par la même Gateway (`/api/dashboard/**`) et s'abonne à tous les événements RabbitMQ. L'architecture est donc **polyglotte** : les services ne partagent que des contrats HTTP et des messages.

C'est un **travail de toute l'équipe** : chaque membre publie les événements de son microservice, ajoute leur traitement dans `Backend/ms-dashboard/src/handlers/index.js` et code sa carte dans l'écran Angular `/dashboard`. Détails : [`Backend/ms-dashboard/README.md`](Backend/ms-dashboard/README.md).

Scénario complet : [`sequence-signalement-notification.png`](Documentation/Diagrams/sequence-signalement-notification.png)

## 5. Technologies

| Couche | Choix |
|---|---|
| Frontend | Angular 17, Leaflet (carte), keycloak-angular |
| Microservices | Java 17, Spring Boot 3.3, Spring Data JPA, Spring Data MongoDB (MS1-MS5) |
| Service commun | **Node.js 20**, Express, Mongoose, amqplib, eureka-js-client (MS6) |
| Spring Cloud | Eureka, Gateway, OpenFeign |
| Sécurité | Keycloak 24 (OAuth2 / JWT, rôles CITOYEN, BENEVOLE, COORDINATEUR, ADMIN) |
| Données | H2 (MS1-3), MySQL 8 (MS4), MongoDB 7 (MS5) |
| Messagerie | RabbitMQ (Spring AMQP) |
| Déploiement | Docker, Docker Compose |
| Outils | Git / GitHub, GitHub Projects, Postman |

## 6. Répartition des tâches

| Membre | Microservice | Tâche transverse | Frontend |
|---|---|---|---|
| Sameh Sellami | MS1 Signalement | Eureka Server, README et documentation | Écran Signalements |
| Arij Selmi | MS2 Bénévoles | API Gateway (routes, CORS) | Écran Bénévoles |
| Anas Khelifi | MS3 Missions | Clients OpenFeign, configuration RabbitMQ | Écran Missions |
| Moncef Ben Salem | MS4 Ressources | Docker Compose, MySQL | Écran Ressources |
| Youssef Gaddes | MS5 Localisation | Keycloak (realm, rôles), MongoDB | Carte Leaflet |
| **Toute l'équipe** | **MS6 Tableau de bord (Node.js)** | Ses événements RabbitMQ + leur traitement | Sa carte du `/dashboard` |

Chaque membre est responsable de son service de bout en bout : entités, API, tests Postman, Dockerfile, écran Angular.

## 7. Organisation Git et gestion de projet

- `main` : version stable démontrée en séance (tag par jalon).
- `develop` : branche d'intégration.
- `feature/<ms>-<sujet>` (ex. `feature/ms3-affectation`) : une branche par tâche, créée depuis `develop`.
- Fusion **uniquement par Pull Request**, relue par un autre membre.
- Messages de commit : `feat(ms3): ...`, `fix(gateway): ...`, `docs: ...`.
- **GitHub Projects** (Kanban : Backlog → À faire → En cours → En revue → Terminé), une issue par tâche, un jalon par séance, étiquettes `ms1`…`ms5`, `frontend`, `infra`.

![Organisation Git](Documentation/Diagrams/organisation-git.png)

## 8. Planning prévisionnel

| Séance | Objectif | Livrable |
|---|---|---|
| **S4** | Conception | Dépôt Git, diagrammes, présentation ✅ |
| S5 | Socle | Eureka + Gateway, CRUD de chaque MS, squelette Node MS6 monté ensemble |
| S6 | Données | H2 / MySQL / MongoDB, collection Postman |
| S7 | Synchrone | OpenFeign : affectation des missions |
| S8 | Asynchrone + sécurité | RabbitMQ (dont les événements vers MS6), Keycloak et rôles |
| S9 | Client + conteneurs | Écrans Angular, Docker Compose complet |
| S10 | Démo finale | Intégration, tests, soutenance |

## 9. Principaux risques

| Risque | Impact | Parade |
|---|---|---|
| Contrats d'API qui divergent | Élevé | Contrats figés en S4, collection Postman partagée, modification par PR |
| Intégration tardive | Élevé | Merge sur `develop` chaque semaine, `docker compose up` testé à chaque séance |
| Configuration Keycloak complexe | Moyen | Sécurité ajoutée en S8, realm exporté en JSON dans le dépôt |
| Démarrage et ressources Docker | Moyen | `depends_on`, lancement possible service par service |
| Conflits Git, absence d'un membre | Moyen | Branche par tâche, revues croisées, binôme de secours |
| MS6 en Node.js (langage moins pratiqué, pas de propriétaire unique) | Moyen | Code court, squelette monté ensemble en S5, handlers séparés par membre |

## Structure du dépôt

```
crisisconnect/
├── Backend/
│   ├── eureka-server/        api-gateway/
│   ├── ms-signalement/       ms-benevoles/       ms-missions/
│   ├── ms-ressources/        ms-localisation/
│   ├── ms-dashboard/         # MS6 commun — Node.js
│   └── docker-compose.yml
├── Frontend/                 # Angular 17
├── Documentation/
│   ├── Presentation/         # .pptx + .pdf
│   └── Diagrams/             # .png, .svg + sources (Mermaid / Graphviz)
└── README.md
```

## Démarrage rapide

```bash
cd Backend
docker compose up -d mysql mongodb rabbitmq keycloak
# puis dans chaque service Java : mvn spring-boot:run  (eureka-server en premier)
cd ms-dashboard && npm install && npm start && cd ..   # MS6 Node.js
cd ../Frontend && npm install && npm start
```

> **État à la séance 4** : conception validée et squelettes en place (entités, repositories, contrôleurs conformes aux contrats). Logique d'affectation, RabbitMQ et sécurité à venir selon le planning.

## Équipe Micro Mafia

Sameh Sellami · Arij Selmi · Anas Khelifi · Moncef Ben Salem · Youssef Gaddes
