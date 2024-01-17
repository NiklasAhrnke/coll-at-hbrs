package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contact {

    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID contactId;

    @Column(nullable = false, length = 256)
    private String email;

    @Column(length = 32)
    private String phone_number;
}
