package de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Reports")
public class Report {

    @Id
    @Column(unique = true, nullable = false)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID reportId;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true, nullable = false, name = "Reportee")
    private User reportee;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true, nullable = false, name = "Reporter")
    private User reporter;

    @Column(nullable = false, name = "Timestamp")
    private LocalDateTime timeStamp;
}
