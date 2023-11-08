package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(schema = "public", name = "tab_advertisementCategory")
@Data
public class AdvertisementCategory {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID advertisementCategoryID;

    @Column(nullable = false, length = 64)
    private String name;
}
