package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table
@Data
public class Student {

    @Id @GeneratedValue
    private UUID id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String degreeProgramm;
    private Instant dateOfBirth;
    private int registrationNumber;
    private String email;
    private String phoneNumber;
    private String description;
    private String street;
    private String postalCode;
    private String town;
    private byte[] picture;
    private UUID cV;
    private boolean deprecated;
}
