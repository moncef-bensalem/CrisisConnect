package tn.esprit.crisisconnect.localisation.controller;

import tn.esprit.crisisconnect.localisation.document.VolunteerLocation;
import tn.esprit.crisisconnect.localisation.repository.VolunteerLocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

/** Contrat d'API MS5 — positions (exposé via la Gateway sur /api/locations). */
@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {

    private final VolunteerLocationRepository repository;

    @PutMapping("/{volunteerId}")
    public VolunteerLocation update(@PathVariable Long volunteerId,
                                    @RequestParam double lat, @RequestParam double lng) {
        return repository.save(VolunteerLocation.builder()
                .volunteerId(volunteerId)
                .position(new GeoJsonPoint(lng, lat))
                .updatedAt(LocalDateTime.now())
                .build());
    }

    /** Renvoie les identifiants des bénévoles dans le rayon donné, du plus proche au plus loin. */
    @GetMapping("/nearby")
    public List<Long> nearby(@RequestParam double lat, @RequestParam double lng,
                             @RequestParam(defaultValue = "10") double radiusKm) {
        return repository.findByPositionNear(new Point(lng, lat), new Distance(radiusKm, Metrics.KILOMETERS))
                .stream().map(VolunteerLocation::getVolunteerId).toList();
    }
}
