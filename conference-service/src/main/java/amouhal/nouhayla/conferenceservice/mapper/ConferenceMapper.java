package amouhal.nouhayla.conferenceservice.mapper;

import amouhal.nouhayla.conferenceservice.dto.ConferenceDTO;
import amouhal.nouhayla.conferenceservice.entity.Conference;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ConferenceMapper {
    ConferenceDTO toDto(Conference c);
    Conference toEntity(ConferenceDTO dto);
    List<ConferenceDTO> toDtoList(List<Conference> list);
}
