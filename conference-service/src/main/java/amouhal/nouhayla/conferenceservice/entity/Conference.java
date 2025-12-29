package amouhal.nouhayla.conferenceservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
public class Conference {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    @Enumerated(EnumType.STRING)
    private TypeConference type;
    private LocalDateTime date;

    public Conference(String titre, Long id, TypeConference type, LocalDateTime date, int duree, int inscrits, double score, Long keynoteId) {
        this.titre = titre;
        this.id = id;
        this.type = type;
        this.date = date;
        this.duree = duree;
        this.inscrits = inscrits;
        this.score = score;
        this.keynoteId = keynoteId;
    }

    public Conference() {
    }

    private int duree;
    private int inscrits;
    private double score;
    private Long keynoteId;
}
