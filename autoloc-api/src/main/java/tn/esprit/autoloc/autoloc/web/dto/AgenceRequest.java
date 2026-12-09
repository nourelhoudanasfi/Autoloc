package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AgenceRequest(

        @NotBlank(message = "Le nom de l'agence est obligatoire.")
        @Size(max = 100, message = "Le nom de l'agence ne doit pas dépasser 100 caractères.")
        String nom,

        @NotBlank(message = "La ville est obligatoire.")
        @Size(max = 50, message = "La ville ne doit pas dépasser 50 caractères.")
        String ville,

        @NotBlank(message = "L'adresse est obligatoire.")
        @Size(max = 255, message = "L'adresse ne doit pas dépasser 255 caractères.")
        String adresse,

        @Pattern(regexp = "^(\\+216)?[0-9]{8}$",
                message = "Le téléphone doit contenir 8 chiffres (éventuellement précédés de +216).")
        String telephone,

        List<@Valid EmployeRequest> employes
) { }
