package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.EmploymentTypeDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmploymentTypeRepository extends JpaRepository<EmploymentType, UUID> {
    EmploymentTypeDTO findEmploymentTypeByName(String name);
}
