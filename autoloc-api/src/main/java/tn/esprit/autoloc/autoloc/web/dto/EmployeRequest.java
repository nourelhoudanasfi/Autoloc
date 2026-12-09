package tn.esprit.autoloc.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tn.esprit.autoloc.autoloc.domain.RoleEmploye;

public record EmployeRequest(

        @NotBlank(message = "Le nom de l'employé est obligatoire.")
        @Size(max = 50, message = "Le nom de l'employé ne doit pas dépasser 50 caractères.")
        String nom,

        @NotBlank(message = "Le prénom de l'employé est obligatoire.")
        @Size(max = 50, message = "Le prénom de l'employé ne doit pas dépasser 50 caractères.")
        String prenom,

        @NotNull(message = "Le rôle de l'employé est obligatoire.")
        RoleEmploye role
) { }
