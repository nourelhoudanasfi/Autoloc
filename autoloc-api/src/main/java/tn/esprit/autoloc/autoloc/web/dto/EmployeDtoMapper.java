package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autoloc.domain.Employe;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeDtoMapper {

    @Mapping(target = "agenceId", source = "agence.id")
    @Mapping(target = "agenceNom", source = "agence.nom")
    EmployeDTO toDto(Employe employe);

    List<EmployeDTO> toDtoList(List<Employe> employes);
}
