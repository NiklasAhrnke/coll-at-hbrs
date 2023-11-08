package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(schema = "public", name = "tab_advertisement")
@Data
public class Advertisement {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID advertisementID;

    @Column(nullable = false)
    @OneToOne
    @JoinColumn(nullable = false, name = "advertisementCategoryID", referencedColumnName = "advertisementCategoryID")
    private AdvertisementCategory advertisementCategory;

    @Column(nullable = false)
    private Instant creationDate;

    @Column(nullable = false)
    private Instant startOffDate;

    @OneToOne
    @JoinColumn(nullable = false, name = "contactID", referencedColumnName = "contactID")
    private Contact contact;

    @OneToOne
    @JoinColumn(nullable = false, name = "addressID", referencedColumnName = "addressID")
    private Address address;

    @OneToOne
    @JoinColumn(nullable = false, name = "companyID", referencedColumnName = "companyID")
    private Company company;

    @Column(nullable = false, length = 8192)
    private String qualifications;

    @Column(nullable = false, length = 8192)
    private String workDescription;

    @Column(nullable = false, length = 8192)
    private String benefits;

    @Column(nullable = false, length = 64)
    private String workHours;

    @Column
    private double minSalary;

    @Column
    private double maxSalary;

    @OneToOne
    @JoinColumn(nullable = false, name = "employementTypeID", referencedColumnName = "employementTypeID")
    private EmploymentType employmentType;
}
