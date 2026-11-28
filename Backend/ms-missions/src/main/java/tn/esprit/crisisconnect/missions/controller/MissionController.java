package tn.esprit.crisisconnect.missions.controller;

import tn.esprit.crisisconnect.missions.entity.Mission;
import tn.esprit.crisisconnect.missions.entity.MissionStatus;
import tn.esprit.crisisconnect.missions.repository.MissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

/** Contrat d'API MS3 (exposé via la Gateway sur /api/missions). */
@RestController
@RequestMapping("/api/missions")
@RequiredArgsConstructor
public class MissionController {

    private final MissionRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mission create(@RequestBody Mission mission) {
        mission.setStatus(MissionStatus.CREEE);
        mission.setCreatedAt(LocalDateTime.now());
        return repository.save(mission);
    }

    @GetMapping
    public List<Mission> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Mission get(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mission introuvable"));
    }

    /**
     * Affectation (S7) :
     * 1. LocationClient  -> bénévoles proches (MS5)
     * 2. VolunteerClient -> filtrer par compétence + disponibilité (MS2)
     * 3. ResourceClient  -> réserver les ressources (MS4)
     * 4. publier "mission.assigned" sur RabbitMQ (S8) -> notification par MS5
     */
    @PostMapping("/{id}/assign")
    public Mission assign(@PathVariable Long id, @RequestBody List<Long> volunteerIds) {
        Mission mission = get(id);
        mission.getVolunteerIds().addAll(volunteerIds);
        mission.setStatus(MissionStatus.AFFECTEE);
        return repository.save(mission);
    }
}
