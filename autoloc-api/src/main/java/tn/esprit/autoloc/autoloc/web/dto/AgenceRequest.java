package tn.esprit.autoloc.autoloc.web.dto;

import java.util.List;

public record AgenceRequest(
        String nom,
        String ville,
        String adresse,
        String telephone,
        List<EmployeRequest> employes
) { }