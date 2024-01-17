package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.EmploymentTypeDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import lombok.NoArgsConstructor;

import java.util.LinkedList;
import java.util.List;


@NoArgsConstructor
public class EmploymentTypeFactory {
    public static EmploymentType createEmploymentType(EmploymentTypeDTO employmentTypeDTO) {
        EmploymentType employmentType = new EmploymentType();
        employmentType.setName(employmentTypeDTO.getName());
        employmentType.setEmploymentTypeId(employmentTypeDTO.getEmployment_type_id());

        return employmentType;
    }

    public static EmploymentTypeDTO createEmploymentTypeDTO(EmploymentType employmentType){
        return employmentType == null ? null : new EmploymentTypeDTO(
                employmentType.getEmploymentTypeId(),
                employmentType.getName()
        );
    }
}
