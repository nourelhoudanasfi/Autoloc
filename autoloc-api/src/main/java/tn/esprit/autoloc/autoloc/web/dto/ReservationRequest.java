package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationRequest(
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long vehiculeId,
        Long clientId,
        Long contratId
) { }