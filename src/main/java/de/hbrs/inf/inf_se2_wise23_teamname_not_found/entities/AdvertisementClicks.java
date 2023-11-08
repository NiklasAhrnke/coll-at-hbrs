package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Data
public class AdvertisementClicks {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID advertisementClicksID;

    @Column(nullable = false)
    @Type(type = "uuid-char")
    private UUID studentID;

    @Column(nullable = false)
    @Type(type = "uuid-char")
    private UUID companyID;

    @Column(nullable = false)
    @Type(type = "uuid-char")
    private UUID advertisementID;

    @Column(nullable = false)
    private Instant clickDate;

    @Column(nullable = false)
    private int clickCount;
}
