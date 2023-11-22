package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.*;
import org.hibernate.annotations.Type;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {
    private UUID studentId;
    private String firstName;
    private String lastName;
    private String degreeProgram;
    private LocalDate dateOfBirth;
    private Integer registrationNumber;
    private UserDTO user;
    private CurriculumVitaeDTO curriculumVitae;
    private UUID userId;
    private String username;
    private String password;
    private String description;
    private byte[] picture;
    private Boolean deprecated;
    private ContactDTO contact;
    private AddressDTO address;
    private String phone_number;
    private String email;
}
