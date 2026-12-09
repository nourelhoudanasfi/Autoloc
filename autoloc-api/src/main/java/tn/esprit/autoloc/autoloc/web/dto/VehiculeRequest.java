package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import tn.esprit.autoloc.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;

public record VehiculeRequest(

        @NotBlank(message = "L'immatriculation est obligatoire.")
        @Size(max = 20, message = "L'immatriculation ne doit pas dépasser 20 caractères.")
        @Pattern(regexp = "^[A-Za-z0-9 -]+$",
                message = "L'immatriculation ne doit contenir que des lettres, des chiffres, des espaces ou des tirets.")
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire.")
        @Size(max = 50, message = "La marque ne doit pas dépasser 50 caractères.")
        String marque,

        @NotBlank(message = "Le modèle est obligatoire.")
        @Size(max = 50, message = "Le modèle ne doit pas dépasser 50 caractères.")
        String modele,

        @NotNull(message = "La catégorie est obligatoire.")
        CategorieVehicule categorie,

        @NotNull(message = "Le tarif journalier est obligatoire.")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le tarif journalier doit être strictement positif.")
        @Digits(integer = 8, fraction = 2, message = "Le tarif journalier doit avoir au plus 8 chiffres et 2 décimales.")
        BigDecimal tarifJournalier,

        @NotNull(message = "Le statut est obligatoire.")
        StatutVehicule statut
) { }
