package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Client;

public final class ClientMapper {

    private ClientMapper() { }

    public static Client toEntity(ClientRequest dto) {
        Client c = new Client();
        c.setNom(dto.nom());
        c.setPrenom(dto.prenom());
        c.setEmail(dto.email());
        c.setTelephone(dto.telephone());
        c.setNumPermis(dto.numPermis());
        c.setDateInscription(dto.dateInscription());
        return c;
    }
}