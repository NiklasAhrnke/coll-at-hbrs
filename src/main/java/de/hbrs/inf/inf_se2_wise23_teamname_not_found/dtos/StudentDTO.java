package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {
    // attributes of student entity
    private UUID studentId;
    private String firstName;
    private String lastName;
    private String degreeProgram;
    private LocalDate dateOfBirth;
    private Integer registrationNumber;

    // attributes of user entity
    private UUID userId;
    private String username;
    private String password;
    private String description;
    private byte[] picture;
    private Boolean deprecated;

    // attributes of contact entity
    private UUID contactId;
    private String email;
    private String phone_number;

    // attributes of address entity
    private UUID addressId;
    private String street;
    private String houseNumber;
    private String postalCode;
    private String town;

    // attributes of curriculum vitae entity
    private UUID curriculumVitaeId;
    private String hash;
    private byte[] curriculumVitaeData;
}
