package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Data
public class Advertisement {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID advertisementID;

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
    @JoinColumn(nullable = false, name = "employmentTypeID", referencedColumnName = "employmentTypeID")
    private EmploymentType employmentType;
}
