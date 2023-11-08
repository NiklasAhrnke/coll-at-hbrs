package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(schema = "public", name = "tab_address")
@Data
public class Address {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID addressID;

    @Column(nullable = false, length = 256)
    private String street;

    @Column(nullable = false, length = 8)
    private String houseNumber;

    @Column(nullable = false, length = 8)
    private String postalCode;

    @Column(nullable = false, length = 64)
    private String town;
}
