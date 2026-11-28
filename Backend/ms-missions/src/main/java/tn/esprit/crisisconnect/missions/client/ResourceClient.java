package tn.esprit.crisisconnect.missions.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

/** Appel synchrone MS3 -> MS4 (réservation de ressources pour une mission). */
@FeignClient(name = "ms-ressources")
public interface ResourceClient {
    @PostMapping("/api/resources/{id}/reserve")
    Map<String, Object> reserve(@PathVariable("id") Long resourceId,
                                @RequestParam("missionId") Long missionId,
                                @RequestParam("quantity") int quantity);
}
