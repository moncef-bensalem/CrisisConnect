# Frontend — CrisisConnect (Angular 17)

Application cliente unique. Elle appelle **uniquement la Gateway** (`http://localhost:8080/api`).

```bash
npm install
npm start          # http://localhost:4200
```

| Écran | Route | Microservice | Responsable |
|---|---|---|---|
| Tableau de bord (commun) | `/dashboard` | MS6 (Node.js) | Toute l'équipe |
| Signalements | `/incidents` | MS1 | Sameh |
| Bénévoles | `/volunteers` | MS2 | Arij |
| Missions | `/missions` | MS3 | Anas |
| Ressources | `/resources` | MS4 | Moncef |
| Carte (Leaflet) | `/map` | MS5 | Youssef |

État S4 : squelette (routing, service API, un composant par microservice).
Authentification Keycloak (`keycloak-angular`) prévue en séance 8.
