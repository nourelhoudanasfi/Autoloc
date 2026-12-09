package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.autoloc.domain.Equipement;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface EquipementDtoMapper {

    EquipementDTO toDto(Equipement equipement);

    List<EquipementDTO> toDtoList(List<Equipement> equipements);

    Set<EquipementDTO> toDtoSet(Set<Equipement> equipements);
}
