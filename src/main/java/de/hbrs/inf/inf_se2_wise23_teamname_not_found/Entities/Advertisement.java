package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(schema = "dbs_SE2", name = "tab_advertisement")
@Data
public class Advertisement {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID advertisementID;

    @Column(nullable = false)
    private UUID advertisementCategoryID;

    @Column(nullable = false)
    private Instant creationDate;

    @Column(nullable = false)
    private Instant startOffDate;

    @Column(nullable = false)
    private UUID companyID;

    @Column(nullable = false, length = 8192)
    private String qualifications;

    @Column(nullable = false, length = 8192)
    private String workDescription;

    @Column(nullable = false, length = 8192)
    private String benefits;

    @Column(nullable = false, length = 64)
    private String workHours;

    @Column()
    private double minSalary;

    @Column()
    private double maxSalary;

    @Column(nullable = false)
    private UUID employmentTypeID;
}
