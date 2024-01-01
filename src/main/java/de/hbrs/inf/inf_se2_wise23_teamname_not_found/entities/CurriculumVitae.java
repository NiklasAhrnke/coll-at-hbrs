package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CurriculumVitae {

    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID curriculumVitaeId;

    @Column(nullable = false, length = 1024)
    private String hash;

    @Column(nullable = false)
    private byte[] curriculumVitaeData;
}
