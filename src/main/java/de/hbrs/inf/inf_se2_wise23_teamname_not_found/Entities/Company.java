package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(schema = "public", name = "tab_companyProfile")
@Data
public class Company {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID companyID;

    @Column(nullable = false, length = 256)
    private String name;

    @Column(nullable = false, length = 128)
    private String industry;

    @Column(length = 1024)
    private String socialMediaLinkedIn;

    @Column(length = 1024)
    private String socialMediaXing;

    @Column(length = 1024)
    private String socialMediaX;

    @Column(length = 1024)
    private String socialMediaInstagram;

    @Column(length = 1024)
    private String socialMediaFacebook;

    @Column(length = 1024)
    private String socialMediaTikTok;

    @Column(nullable = false)
    private double rating;

    @Column(nullable = false)
    private int ratingNumber;

    @OneToOne
    @JoinColumn(nullable = false, unique = true, name = "userID", referencedColumnName = "userID")
    private User user;
}
