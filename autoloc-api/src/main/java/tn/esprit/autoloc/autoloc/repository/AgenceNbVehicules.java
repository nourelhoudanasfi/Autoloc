package tn.esprit.autoloc.autoloc.repository;

public record AgenceNbVehicules(
        Long idAgence,
        String nom,
        String ville,
        int effectif,
        Long nbVehicules,
        long nbEmployes
) { }