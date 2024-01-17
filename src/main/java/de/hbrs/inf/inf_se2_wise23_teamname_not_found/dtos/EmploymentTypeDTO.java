package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmploymentTypeDTO {
    private UUID employment_type_id;
    private long name;
}
