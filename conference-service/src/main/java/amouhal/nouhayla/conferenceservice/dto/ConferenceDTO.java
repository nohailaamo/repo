package amouhal.nouhayla.conferenceservice.dto;

import amouhal.nouhayla.conferenceservice.entity.TypeConference;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConferenceDTO {
        private Long id;
        private String titre;
        private TypeConference type;
        private LocalDateTime date;
        private int duree;

        public Long getId() {
                return id;
        }

        public String getTitre() {
                return titre;
        }

        public TypeConference getType() {
                return type;
        }

        public LocalDateTime getDate() {
                return date;
        }

        public int getDuree() {
                return duree;
        }

        public int getInscrits() {
                return inscrits;
        }

        public double getScore() {
                return score;
        }

        public Long getKeynoteId() {
                return keynoteId;
        }

        private int inscrits;
        private double score;
        private Long keynoteId;
}
