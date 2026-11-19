package tn.esprit.autoloc.autoloc.web.dto;

import java.time.LocalDate;

public record MaintenanceRequest(
        LocalDate dateDebut,
        LocalDate dateFin,
        String description
) { }