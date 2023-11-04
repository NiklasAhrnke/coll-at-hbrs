package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(schema = "dbs_SE2", name = "tab_application")
@Data
public class Application {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID applicationID;

    @Column(nullable = false, length = 256)
    private String title;

    @Column()
    private UUID cvID;

    @Column(length = 8192)
    private String applicationLetter;

    @Column(nullable = false)
    private UUID advertisementID;

    @Column(nullable = false)
    private UUID studentID;

    @Column(nullable = false)
    private Instant creationDate;
}
