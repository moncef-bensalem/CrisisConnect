package tn.esprit.crisisconnect.ressources.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Resource {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ResourceType type;

    private String name;          // ex. "Bouteilles d'eau 1,5 L", "Abri école Ennasr"
    private Integer quantity;     // stock total
    private Integer reserved;     // quantité déjà réservée
    private String unit;          // ex. "bouteilles", "places", "véhicules"
    private String location;
}
