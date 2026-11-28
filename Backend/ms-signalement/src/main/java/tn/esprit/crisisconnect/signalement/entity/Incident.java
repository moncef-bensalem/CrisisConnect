package tn.esprit.crisisconnect.signalement.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Incident {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private IncidentType type;

    private String description;
    private String needType;      // ex. EAU, ABRI, EVACUATION, SOINS
    private Integer peopleCount;  // nombre de personnes concernées
    private Double latitude;
    private Double longitude;
    private String citizenId;     // identifiant Keycloak du citoyen

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    private LocalDateTime createdAt;
}
