package tn.esprit.crisisconnect.signalement.controller;

import tn.esprit.crisisconnect.signalement.entity.Incident;
import tn.esprit.crisisconnect.signalement.entity.IncidentStatus;
import tn.esprit.crisisconnect.signalement.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

/** Contrat d'API MS1 (exposé via la Gateway sur /api/incidents). */
@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Incident create(@RequestBody Incident incident) {
        incident.setStatus(IncidentStatus.SIGNALE);
        incident.setCreatedAt(LocalDateTime.now());
        Incident saved = repository.save(incident);
        // TODO S8 : publier l'événement "incident.created" sur RabbitMQ (consommé par MS3)
        return saved;
    }

    @GetMapping
    public List<Incident> list(@RequestParam(required = false) IncidentStatus status) {
        return status == null ? repository.findAll() : repository.findByStatus(status);
    }

    @PatchMapping("/{id}/status")
    public Incident updateStatus(@PathVariable Long id, @RequestParam IncidentStatus status) {
        Incident incident = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Incident introuvable"));
        incident.setStatus(status);
        return repository.save(incident);
    }
}
