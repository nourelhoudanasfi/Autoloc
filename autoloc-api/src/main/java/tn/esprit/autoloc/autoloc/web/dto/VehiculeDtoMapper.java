package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring", uses = EquipementDtoMapper.class)
public interface VehiculeDtoMapper {

    @Mapping(target = "agenceId", source = "agence.id")
    @Mapping(target = "agenceNom", source = "agence.nom")
    VehiculeDTO toDto(Vehicule vehicule);

    List<VehiculeDTO> toDtoList(List<Vehicule> vehicules);
}
