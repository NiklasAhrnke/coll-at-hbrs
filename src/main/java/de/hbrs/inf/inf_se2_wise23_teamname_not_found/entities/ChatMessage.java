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
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    @Id
    @Column(nullable = false, unique = true)
    @Type(type = "uuid-char")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID chatId;

    @Column(nullable = false, length = 256)
    private String text;

    @Column(nullable = false)
    private LocalDateTime timeStamp;

    @OneToOne
    @JoinColumn(nullable = false)
    private User sender;

    @OneToOne
    @JoinColumn(nullable = false)
    private User peer;
}
