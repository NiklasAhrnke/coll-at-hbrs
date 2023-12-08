package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID addressId;

    @Column(nullable = false, length = 256)
    private String street;

    @Column(nullable = false, length = 8)
    private String houseNumber;

    @Column(nullable = false, length = 8)
    private String postalCode;

    @Column(nullable = false, length = 64)
    private String town;
}
