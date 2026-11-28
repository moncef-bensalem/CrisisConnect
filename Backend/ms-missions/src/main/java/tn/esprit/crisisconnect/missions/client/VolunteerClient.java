package tn.esprit.crisisconnect.missions.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

/** Appel synchrone MS3 -> MS2 (compétences et disponibilité d'un bénévole). */
@FeignClient(name = "ms-benevoles")
public interface VolunteerClient {
    @GetMapping("/api/volunteers/{id}")
    Map<String, Object> getVolunteer(@PathVariable("id") Long id);
}
