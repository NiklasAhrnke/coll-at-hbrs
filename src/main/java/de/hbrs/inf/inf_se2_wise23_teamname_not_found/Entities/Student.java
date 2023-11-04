package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(schema = "dbs_SE2", name = "tab_studentProfile")
@Data
public class Student {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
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

    @Column(nullable = false, unique = true)
    private UUID userID;

    @Column()
    private UUID cV;
}
