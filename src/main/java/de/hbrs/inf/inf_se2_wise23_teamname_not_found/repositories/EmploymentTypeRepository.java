package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface EmploymentTypeRepository extends JpaRepository<EmploymentType, UUID> {
    EmploymentType findEmploymentTypeByName(String name);
}
