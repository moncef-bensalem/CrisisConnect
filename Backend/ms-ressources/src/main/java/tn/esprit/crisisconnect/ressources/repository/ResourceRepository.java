package tn.esprit.crisisconnect.ressources.repository;

import tn.esprit.crisisconnect.ressources.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
}
