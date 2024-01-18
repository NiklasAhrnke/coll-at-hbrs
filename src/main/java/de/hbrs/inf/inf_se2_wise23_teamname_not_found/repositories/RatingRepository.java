package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Bewertungen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
@Component
public interface RatingRepository extends JpaRepository<Bewertungen, UUID> {
    List<Bewertungen> findAllByCompanyID(UUID companyID);
    Bewertungen findBewertungenByStudentIDAndCompanyID(UUID studentID, UUID companyID);

}
