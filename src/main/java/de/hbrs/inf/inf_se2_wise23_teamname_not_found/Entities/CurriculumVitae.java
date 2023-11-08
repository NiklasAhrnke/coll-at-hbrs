package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(schema = "public", name = "tab_cV")
@Data
public class CurriculumVitae {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID curriculumVitaeID;

    @Column(nullable = false, length = 1024)
    private String hash;

    @Column(nullable = false)
    private byte[] curriculumVitae;
}
