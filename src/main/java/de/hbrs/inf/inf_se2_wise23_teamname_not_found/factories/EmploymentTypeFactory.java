package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.EmploymentTypeDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class EmploymentTypeFactory {
    public static EmploymentType createEmploymentType(EmploymentTypeDTO employmentTypeDTO) {
        EmploymentType employmentType = new EmploymentType();
        employmentType.setName(employmentTypeDTO.getName());
        employmentType.setEmploymentTypeId(employmentTypeDTO.getEmployment_type_id());

        return employmentType;
    }

    public static EmploymentTypeDTO createEmploymentTypeDTO(EmploymentType employmentType){
        EmploymentTypeDTO employmentTypeDTO = new EmploymentTypeDTO();
        employmentTypeDTO.setName(employmentType.getName());
        employmentTypeDTO.setEmployment_type_id(employmentType.getEmploymentTypeId());

        return employmentTypeDTO;
    }
}
