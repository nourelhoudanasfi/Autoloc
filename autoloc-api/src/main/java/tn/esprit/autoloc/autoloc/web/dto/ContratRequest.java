package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratRequest(

        @NotNull(message = "La date de signature est obligatoire.")
        LocalDate dateSignature,

        @NotNull(message = "Le montant total est obligatoire.")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant total doit être strictement positif.")
        @Digits(integer = 10, fraction = 2, message = "Le montant total doit avoir au plus 10 chiffres et 2 décimales.")
        BigDecimal montantTotal,

        boolean valide
) { }
