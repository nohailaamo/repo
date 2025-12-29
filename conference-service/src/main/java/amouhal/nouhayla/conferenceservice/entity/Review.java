package amouhal.nouhayla.conferenceservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long conferenceId;
    private LocalDateTime date;

    public Review() {
    }

    private String texte;

    public Review(Long id, Long conferenceId, LocalDateTime date, String texte, int stars) {
        this.id = id;
        this.conferenceId = conferenceId;
        this.date = date;
        this.texte = texte;
        this.stars = stars;
    }

    @Min(1) @Max(5)
    private int stars;
}

