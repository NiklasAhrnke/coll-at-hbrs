package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(schema = "dbs_SE2", name = "tab_advertisementClicks")
@Data
public class AdvertisementClicks {

    @Id
    @Column(nullable = false)
    private UUID studentID;

    @Column(nullable = false)
    private UUID companyID;

    @Column(nullable = false)
    private UUID advertisementID;

    @Column(nullable = false)
    private Instant clickDate;

    @Column(nullable = false)
    private int clickCount;
}
