package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Data
public class Student {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID studentID;

    @Column(nullable = false, length = 64)
    private String firstName;

    @Column(nullable = false, length = 64)
    private String lastName;

    @Column(nullable = false, length = 256)
    private String degreeProgram;

    @Column(nullable = false)
    private Instant dateOfBirth;

    @Column(nullable = false, unique = true)
    private int registrationNumber;

    @Column(nullable = true, unique = true)
    @Type(type = "uuid-char")
    private UUID userID;

    @Column(nullable = true, unique = true)
    @Type(type = "uuid-char")
    private UUID cV;
}
