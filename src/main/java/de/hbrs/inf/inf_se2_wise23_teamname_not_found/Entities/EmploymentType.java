package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(schema = "dbs_SE2", name = "tab_employmentType")
@Data
public class EmploymentType {
    @Id
    @GeneratedValue
    @Column(nullable = false, unique = true)
    private UUID employmentTypeID;

    @Column(nullable = false, length = 64)
    private String name;
}
