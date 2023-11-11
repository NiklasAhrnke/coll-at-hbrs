package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID userId;

    @Column(nullable = false, unique = true, length = 128)
    private String username;

    @Column(nullable = false, length = 512)
    private String password;

    @Column(length = 4096)
    private String description;

    @Column
    private byte[] picture;

    @Column(nullable = false)
    private Boolean deprecated;

    @OneToOne
    @JoinColumn(nullable = false)
    private Contact contact;

    @OneToOne
    @JoinColumn(nullable = false)
    private Address address;
}
