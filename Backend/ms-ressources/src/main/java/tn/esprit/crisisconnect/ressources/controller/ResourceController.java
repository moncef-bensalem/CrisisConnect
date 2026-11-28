package tn.esprit.crisisconnect.ressources.controller;

import tn.esprit.crisisconnect.ressources.entity.Reservation;
import tn.esprit.crisisconnect.ressources.entity.Resource;
import tn.esprit.crisisconnect.ressources.repository.ReservationRepository;
import tn.esprit.crisisconnect.ressources.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

/** Contrat d'API MS4 (exposé via la Gateway sur /api/resources). */
@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceRepository resources;
    private final ReservationRepository reservations;

    @GetMapping
    public List<Resource> list() {
        return resources.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resource create(@RequestBody Resource resource) {
        if (resource.getReserved() == null) resource.setReserved(0);
        return resources.save(resource);
    }

    @PutMapping("/{id}/stock")
    public Resource updateStock(@PathVariable Long id, @RequestParam int quantity) {
        Resource r = find(id);
        r.setQuantity(quantity);
        return resources.save(r);
    }

    @PostMapping("/{id}/reserve")
    @Transactional
    public Reservation reserve(@PathVariable Long id, @RequestParam Long missionId, @RequestParam int quantity) {
        Resource r = find(id);
        int free = r.getQuantity() - (r.getReserved() == null ? 0 : r.getReserved());
        if (quantity > free) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant (" + free + " disponibles)");
        }
        r.setReserved((r.getReserved() == null ? 0 : r.getReserved()) + quantity);
        resources.save(r);
        return reservations.save(Reservation.builder()
                .resource(r).missionId(missionId).quantity(quantity).reservedAt(LocalDateTime.now()).build());
    }

    private Resource find(Long id) {
        return resources.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ressource introuvable"));
    }
}
