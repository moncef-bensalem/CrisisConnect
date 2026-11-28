# Documentation

## Presentation/
- `CrisisConnect_S4_Presentation.pptx` — présentation de la séance 4 (15 diapositives)
- `CrisisConnect_S4_Presentation.pdf` — même présentation en PDF (lien direct à mettre dans Blackboard)

## Diagrams/

| Fichier | Contenu |
|---|---|
| `architecture-globale.png` / `.svg` | Diagramme d'architecture globale (Gateway, Eureka, Keycloak, 5 MS Spring + MS6 Node.js, bases, RabbitMQ) |
| `cas-utilisation.png` / `.svg` | Acteurs et cas d'utilisation |
| `diagramme-classes.png` / `.svg` | Modèle de données de chaque microservice et références entre services |
| `sequence-signalement-notification.png` / `.svg` | Scénario complet : du signalement à la notification |
| `organisation-git.png` / `.svg` | Stratégie de branches Git |

Les sources éditables sont dans `Diagrams/src/` :

```bash
# Graphviz
dot -Tpng -Gdpi=200 src/architecture-globale.dot -o architecture-globale.png
# Mermaid (npm i -g @mermaid-js/mermaid-cli)
mmdc -i src/diagramme-classes.mmd -o diagramme-classes.png -s 3
```
