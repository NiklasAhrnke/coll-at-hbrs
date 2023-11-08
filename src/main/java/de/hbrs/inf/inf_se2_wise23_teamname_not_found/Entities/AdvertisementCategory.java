package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
public class AdvertisementCategory {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID advertisementCategoryID;

    @Column(nullable = false, length = 64)
    private String name;
}
