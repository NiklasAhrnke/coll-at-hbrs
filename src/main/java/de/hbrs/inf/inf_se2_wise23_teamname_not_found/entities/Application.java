package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.bytebuddy.asm.Advice;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID applicationId;

    @Column(nullable = false, length = 256)
    private String title;

    @ManyToOne
    @JoinColumn
    private CurriculumVitae curriculumVitae;

    @Column(length = 8192)
    private String applicationLetter;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Advertisement advertisement;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Student student;

    @Column(nullable = false)
    private LocalDate creationDate;
}
