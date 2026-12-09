package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ClientRequest(

        @NotBlank(message = "Le nom est obligatoire.")
        @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères.")
        String nom,

        @NotBlank(message = "Le prénom est obligatoire.")
        @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères.")
        String prenom,

        @NotBlank(message = "L'email est obligatoire.")
        @Email(message = "L'email n'est pas valide.")
        String email,

        @NotBlank(message = "Le téléphone est obligatoire.")
        @Pattern(regexp = "^(\\+216)?[0-9]{8}$",
                message = "Le téléphone doit contenir 8 chiffres (éventuellement précédés de +216).")
        String telephone,

        @NotBlank(message = "Le numéro de permis est obligatoire.")
        @Size(max = 30, message = "Le numéro de permis ne doit pas dépasser 30 caractères.")
        String numPermis,

        @PastOrPresent(message = "La date d'inscription ne peut pas être dans le futur.")
        LocalDate dateInscription
) { }
