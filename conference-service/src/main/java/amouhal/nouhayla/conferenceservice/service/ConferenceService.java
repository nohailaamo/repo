package amouhal.nouhayla.conferenceservice.service;

import amouhal.nouhayla.conferenceservice.entity.Conference;
import amouhal.nouhayla.conferenceservice.entity.Review;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import amouhal.nouhayla.conferenceservice.repository.ConferenceRepository;
import amouhal.nouhayla.conferenceservice.repository.ReviewRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class ConferenceService {
    private final ConferenceRepository conferenceRepo;
    private final ReviewRepository reviewRepo;

    public Conference saveConference(Conference c) {
        return conferenceRepo.save(c);
    }

    public Review addReview(Long conferenceId, Review r) {
        r.setConferenceId(conferenceId);
        r.setDate(LocalDateTime.now());
        Review saved = reviewRepo.save(r);
        updateScore(conferenceId);
        return saved;
    }

    public void updateScore(Long conferenceId) {
        List<Review> reviews = reviewRepo.findByConferenceId(conferenceId);
        double avg = reviews.stream().mapToInt(Review::getStars).average().orElse(0);
        Conference conf = conferenceRepo.findById(conferenceId).orElseThrow();
        conf.setScore(avg);
        conferenceRepo.save(conf);
    }

    public List<Review> getReviews(Long conferenceId) {
        return reviewRepo.findByConferenceId(conferenceId);
    }

    public List<Conference> getAll() {
        return conferenceRepo.findAll();
    }

    public Optional<Conference> getById(Long id) {
        return conferenceRepo.findById(id);
    }

    public void delete(Long id) {
        conferenceRepo.deleteById(id);
    }
}

