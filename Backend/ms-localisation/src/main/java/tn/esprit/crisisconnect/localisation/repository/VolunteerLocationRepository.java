package tn.esprit.crisisconnect.localisation.repository;

import tn.esprit.crisisconnect.localisation.document.VolunteerLocation;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface VolunteerLocationRepository extends MongoRepository<VolunteerLocation, Long> {
    /** Requête géospatiale MongoDB ($nearSphere) : bénévoles triés du plus proche au plus loin. */
    List<VolunteerLocation> findByPositionNear(Point point, Distance distance);
}
