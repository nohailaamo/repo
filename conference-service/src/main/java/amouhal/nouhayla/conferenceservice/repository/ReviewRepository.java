package amouhal.nouhayla.conferenceservice.repository;

import amouhal.nouhayla.conferenceservice.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> { List<Review> findByConferenceId(Long conferenceId); }