package amouhal.nouhayla.conferenceservice.controller;

import amouhal.nouhayla.conferenceservice.dto.ConferenceDTO;
import amouhal.nouhayla.conferenceservice.dto.ReviewDTO;
import amouhal.nouhayla.conferenceservice.entity.Conference;
import amouhal.nouhayla.conferenceservice.entity.Review;
import amouhal.nouhayla.conferenceservice.mapper.ConferenceMapper;
import amouhal.nouhayla.conferenceservice.mapper.ReviewMapper;
import amouhal.nouhayla.conferenceservice.service.ConferenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conferences")
@RequiredArgsConstructor
public class ConferenceController {

    private final ConferenceService service;
    private final ConferenceMapper conferenceMapper;
    private final ReviewMapper reviewMapper;

    @GetMapping
    public List<ConferenceDTO> getAll() {
        return conferenceMapper.toDtoList(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConferenceDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(conferenceMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ConferenceDTO create(@RequestBody ConferenceDTO dto) {
        Conference saved = service.saveConference(conferenceMapper.toEntity(dto));
        return conferenceMapper.toDto(saved);
    }

    @PostMapping("/{id}/reviews")
    public ReviewDTO addReview(@PathVariable Long id, @RequestBody ReviewDTO dto) {
        Review saved = service.addReview(id, reviewMapper.toEntity(dto));
        return reviewMapper.toDto(saved);
    }

    @GetMapping("/{id}/reviews")
    public List<ReviewDTO> getReviews(@PathVariable Long id) {
        return reviewMapper.toDtoList(service.getReviews(id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
