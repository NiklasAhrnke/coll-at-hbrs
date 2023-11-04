package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(schema = "dbs_SE2", name = "tab_cV")
@Data
public class cV {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID cvID;

    @Column(nullable = false, length = 1024)
    private String hash;

    @Column(nullable = false)
    private byte[] cV;
}
