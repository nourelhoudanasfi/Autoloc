package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;

public record VehiculeRequest(
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut
) { }