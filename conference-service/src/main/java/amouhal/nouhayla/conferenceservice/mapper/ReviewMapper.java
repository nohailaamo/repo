package amouhal.nouhayla.conferenceservice.mapper;

import amouhal.nouhayla.conferenceservice.dto.ReviewDTO;
import amouhal.nouhayla.conferenceservice.entity.Review;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    ReviewDTO toDto(Review r);
    Review toEntity(ReviewDTO dto);
    List<ReviewDTO> toDtoList(List<Review> list);
}
