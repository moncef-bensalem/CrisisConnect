package tn.esprit.crisisconnect.missions.repository;

import tn.esprit.crisisconnect.missions.entity.Mission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MissionRepository extends JpaRepository<Mission, Long> {
}
