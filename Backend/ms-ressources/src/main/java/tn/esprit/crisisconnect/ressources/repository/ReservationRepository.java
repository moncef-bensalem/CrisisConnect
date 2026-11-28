package tn.esprit.crisisconnect.ressources.repository;

import tn.esprit.crisisconnect.ressources.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
