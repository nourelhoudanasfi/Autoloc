package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autoloc.domain.Paiement;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementDtoMapper {

    @Mapping(target = "contratId", source = "contrat.id")
    PaiementDTO toDto(Paiement paiement);

    List<PaiementDTO> toDtoList(List<Paiement> paiements);
}
