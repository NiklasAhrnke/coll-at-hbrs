package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {
    private String firstName;
    private String lastName;
    private String degreeProgram;
    private Instant dateOfBirth;
    private Integer registrationNumber;
    private UserDTO user;
    private CurriculumVitaeDTO curriculumVitae;
}
