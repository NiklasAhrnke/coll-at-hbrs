package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Advertisement {

    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID advertisementId;

    @Column(nullable = false)
    private String title;

    @ManyToOne
    @JoinColumn(nullable = false)
    private AdvertisementCategory advertisementCategory;

    @Column(nullable = false)
    private LocalDate creationDate;

    @Column(nullable = false)
    private LocalDate startOffDate;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Contact contact;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Address address;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Company company;

    @Column(nullable = false, length = 8192)
    private String qualifications;

    @Column(nullable = false, length = 8192)
    private String workDescription;

    @Column(length = 8192)
    private String benefits;

    @Column(nullable = false, length = 64)
    private String workHours;

    @Column
    private Double minSalary;

    @Column
    private Double maxSalary;

    @ManyToOne
    @JoinColumn(nullable = false)
    private EmploymentType employmentType;
}
