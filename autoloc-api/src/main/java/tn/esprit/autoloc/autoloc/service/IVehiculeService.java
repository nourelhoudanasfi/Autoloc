package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    // Étape 6 : tarification de base
    double calculTarif(Vehicule vehicule, int jours);

    // Étape 7 : tarification avec offre
    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);
}