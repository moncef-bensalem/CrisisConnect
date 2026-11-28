package tn.esprit.crisisconnect.signalement.repository;

import tn.esprit.crisisconnect.signalement.entity.Incident;
import tn.esprit.crisisconnect.signalement.entity.IncidentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findByStatus(IncidentStatus status);
}
