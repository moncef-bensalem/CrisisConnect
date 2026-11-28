package tn.esprit.crisisconnect.benevoles.controller;

import tn.esprit.crisisconnect.benevoles.entity.Skill;
import tn.esprit.crisisconnect.benevoles.entity.Volunteer;
import tn.esprit.crisisconnect.benevoles.repository.VolunteerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

/** Contrat d'API MS2 (exposé via la Gateway sur /api/volunteers). */
@RestController
@RequestMapping("/api/volunteers")
@RequiredArgsConstructor
public class VolunteerController {

    private final VolunteerRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Volunteer create(@RequestBody Volunteer volunteer) {
        return repository.save(volunteer);
    }

    @GetMapping
    public List<Volunteer> list(@RequestParam(required = false) Skill skill) {
        return skill == null ? repository.findAll() : repository.findBySkillsContaining(skill);
    }

    @GetMapping("/{id}")
    public Volunteer get(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bénévole introuvable"));
    }

    @PutMapping("/{id}/availability")
    public Volunteer setAvailability(@PathVariable Long id, @RequestParam boolean available) {
        Volunteer v = get(id);
        v.setAvailable(available);
        return repository.save(v);
    }
}
