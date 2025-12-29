package amouhal.nouhayla.conferenceservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewDTO {
        private Long id;
        private Long conferenceId;
        private LocalDateTime date;
        private String texte;
        private int stars;
}

