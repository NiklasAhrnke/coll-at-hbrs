package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.Data;
import org.hibernate.annotations.Type;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.UUID;

@Entity
@Data
public class EmploymentType {
    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    private UUID employmentTypeId;

    @Column(nullable = false, length = 64)
    private String name;
}
