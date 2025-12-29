package amouhal.nouhayla.conferenceservice.repository;

import amouhal.nouhayla.conferenceservice.entity.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {}