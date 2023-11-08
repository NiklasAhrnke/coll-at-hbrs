package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID userID;

    @Column(nullable = false, unique = true, length = 128)
    private String username;

    @Column(nullable = false, length = 512)
    private String password;

    @Column(length = 4096)
    private String description;

    @Column
    private byte[] picture;

    @Column(nullable = false)
    private boolean deprecated;

    @OneToOne
    @JoinColumn(nullable = false, name = "contactID", referencedColumnName = "contactID")
    private Contact contact;

    @OneToOne
    @JoinColumn(nullable = false, name = "addressID", referencedColumnName = "addressID")
    private Address address;
}
