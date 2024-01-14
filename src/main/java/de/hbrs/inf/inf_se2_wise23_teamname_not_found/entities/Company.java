package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Company {

    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID companyId;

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
    private Double rating;

    @Column(nullable = false)
    private Integer ratingNumber;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(nullable = false)
    private User user;

}
