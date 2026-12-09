package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autoloc.domain.Reservation;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationDtoMapper {

    @Mapping(target = "vehiculeId", source = "vehicule.id")
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "contratId", source = "contrat.id")
    ReservationDTO toDto(Reservation reservation);

    List<ReservationDTO> toDtoList(List<Reservation> reservations);
}
