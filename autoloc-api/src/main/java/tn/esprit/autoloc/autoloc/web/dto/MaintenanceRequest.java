package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record MaintenanceRequest(

        @NotNull(message = "La date de début est obligatoire.")
        LocalDate dateDebut,

        LocalDate dateFin,

        @NotBlank(message = "La description est obligatoire.")
        @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères.")
        String description
) {

    // La date de fin est facultative (maintenance en cours), mais si elle est
    // renseignée elle ne peut pas précéder la date de début.
    @AssertTrue(message = "La date de fin doit être postérieure ou égale à la date de début.")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
