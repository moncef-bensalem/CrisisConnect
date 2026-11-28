package tn.esprit.crisisconnect.ressources.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Resource resource;

    private Long missionId;       // référence vers MS3
    private Integer quantity;
    private LocalDateTime reservedAt;
}
