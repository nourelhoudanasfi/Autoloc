package tn.esprit.autoloc.autoloc.web.dto;

import java.time.LocalDate;

public record ClientRequest(
        String nom,
        String prenom,
        String email,
        String telephone,
        String numPermis,
        LocalDate dateInscription
) { }