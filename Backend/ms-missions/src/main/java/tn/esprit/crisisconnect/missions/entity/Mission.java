package tn.esprit.crisisconnect.missions.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Mission {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long incidentId;       // référence vers MS1 (pas de clé étrangère inter-bases)
    private String title;
    private String requiredSkill;  // compétence attendue (ex. SECOURISME)
    private Integer volunteersNeeded;
    private Double latitude;
    private Double longitude;

    @Enumerated(EnumType.STRING)
    private MissionStatus status;

    @ElementCollection(fetch = FetchType.EAGER)
    @Builder.Default
    private Set<Long> volunteerIds = new HashSet<>();   // références vers MS2

    @ElementCollection(fetch = FetchType.EAGER)
    @Builder.Default
    private Set<Long> reservationIds = new HashSet<>(); // références vers MS4

    private LocalDateTime createdAt;
}
