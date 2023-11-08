package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
public class Contact {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID contactID;

    @Column(nullable = false, length = 256)
    private String email;

    @Column(length = 32)
    private String phoneNumber;
}
