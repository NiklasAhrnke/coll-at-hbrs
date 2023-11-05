package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        schema = "public",
        name = "tab_advertisementClicks",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"studentID", "companyID", "advertisementID"})})
@Data
public class AdvertisementClicks {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID advertisementClicksID;

    @OneToOne
    @JoinColumn(nullable = false, name = "studentID", referencedColumnName = "studentID")
    private Student student;

    @OneToOne
    @JoinColumn(nullable = false, name = "companyID", referencedColumnName = "companyID")
    private Company company;

    @OneToOne
    @JoinColumn(nullable = false, name = "advertisementID", referencedColumnName = "advertisementID")
    private Advertisement advertisement;

    @Column(nullable = false)
    private Instant clickDate;

    @Column(nullable = false)
    private int clickCount;
}
