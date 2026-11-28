package tn.esprit.crisisconnect.localisation.controller;

import tn.esprit.crisisconnect.localisation.document.Notification;
import tn.esprit.crisisconnect.localisation.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrat d'API MS5 — notifications (exposé via la Gateway sur /api/notifications).
 * TODO S8 : un @RabbitListener sur "mission.assigned" créera les notifications.
 */
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationRepository repository;

    @GetMapping("/{userId}")
    public List<Notification> forUser(@PathVariable String userId) {
        return repository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
