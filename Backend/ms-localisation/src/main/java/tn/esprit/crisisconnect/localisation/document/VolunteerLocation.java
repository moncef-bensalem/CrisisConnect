package tn.esprit.crisisconnect.localisation.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "volunteer_locations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VolunteerLocation {
    @Id
    private Long volunteerId;     // même identifiant que dans MS2

    @GeoSpatialIndexed(type = GeoSpatialIndexType.GEO_2DSPHERE)
    private GeoJsonPoint position; // (longitude, latitude)

    private LocalDateTime updatedAt;
}
