package tn.esprit.autoloc.autoloc.repository;

// Étape 14 : DTO de la couche dépôt, rempli directement par la requête JPQL
// (expression "SELECT new ...") : une agence et son nombre de véhicules.
public record AgenceNbVehicules(
        Long agenceId,
        String nom,
        String ville,
        Long nbVehicules
) { }
