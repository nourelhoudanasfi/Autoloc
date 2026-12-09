package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.esprit.autoloc.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationRequest(

        @NotNull(message = "La date de début est obligatoire.")
        LocalDate dateDebut,

        @NotNull(message = "La date de fin est obligatoire.")
        LocalDate dateFin,

        @NotNull(message = "Le statut est obligatoire.")
        StatutReservation statut,

        @Positive(message = "L'identifiant du véhicule doit être positif.")
        Long vehiculeId,

        @Positive(message = "L'identifiant du client doit être positif.")
        Long clientId,

        @Positive(message = "L'identifiant du contrat doit être positif.")
        Long contratId
) {

    @AssertTrue(message = "La date de fin doit être postérieure ou égale à la date de début.")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
