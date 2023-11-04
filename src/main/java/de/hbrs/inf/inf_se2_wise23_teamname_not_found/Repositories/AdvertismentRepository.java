package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities.Advertisment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface AdvertismentRepository extends JpaRepository<Advertisment, UUID> {
}
