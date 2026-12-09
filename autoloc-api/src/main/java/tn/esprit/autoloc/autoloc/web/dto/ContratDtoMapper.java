package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autoloc.domain.Contrat;

import java.util.List;

@Mapper(componentModel = "spring", uses = PaiementDtoMapper.class)
public interface ContratDtoMapper {

    @Mapping(target = "reservationId", source = "reservation.id")
    ContratDTO toDto(Contrat contrat);

    List<ContratDTO> toDtoList(List<Contrat> contrats);
}
