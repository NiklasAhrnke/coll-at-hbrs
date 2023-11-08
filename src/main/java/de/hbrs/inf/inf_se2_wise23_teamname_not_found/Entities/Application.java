package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Data
public class Application {

    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID applicationID;

    @Column(nullable = false, length = 256)
    private String title;

    @OneToOne
    @JoinColumn(name = "curriculumVitaeID", referencedColumnName = "curriculumVitaeID")
    private CurriculumVitae curriculumVitae;

    @Column(length = 8192)
    private String applicationLetter;

    @OneToOne
    @JoinColumn(nullable = false, name = "advertisementID", referencedColumnName = "advertisementID")
    private Advertisement advertisement;

    @OneToOne
    @JoinColumn(nullable = false, name = "studentID", referencedColumnName = "studentID")
    private Student student;

    @Column(nullable = false)
    private Instant creationDate;
}
