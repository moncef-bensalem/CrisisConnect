package tn.esprit.crisisconnect.benevoles.repository;

import tn.esprit.crisisconnect.benevoles.entity.Skill;
import tn.esprit.crisisconnect.benevoles.entity.Volunteer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VolunteerRepository extends JpaRepository<Volunteer, Long> {
    List<Volunteer> findBySkillsContaining(Skill skill);
}
