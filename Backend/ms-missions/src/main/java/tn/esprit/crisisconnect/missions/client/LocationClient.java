package tn.esprit.crisisconnect.missions.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

/** Appel synchrone MS3 -> MS5 (identifiants des bénévoles les plus proches). */
@FeignClient(name = "ms-localisation")
public interface LocationClient {
    @GetMapping("/api/locations/nearby")
    List<Long> nearbyVolunteers(@RequestParam("lat") double lat,
                                @RequestParam("lng") double lng,
                                @RequestParam("radiusKm") double radiusKm);
}
