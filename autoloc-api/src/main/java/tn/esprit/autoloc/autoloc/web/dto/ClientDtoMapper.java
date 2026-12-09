package tn.esprit.autoloc.autoloc.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.autoloc.domain.Client;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientDtoMapper {

    ClientDTO toDto(Client client);

    List<ClientDTO> toDtoList(List<Client> clients);
}
