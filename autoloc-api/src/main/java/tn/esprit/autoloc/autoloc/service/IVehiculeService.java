package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Vehicule vehicule, int jours);

    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);

    Vehicule desaffecte(Long id);
    Vehicule affecte(Long vehiculeId, Long agenceId);
    Vehicule affecteEquipement(Long vehiculeId, Long equipementId);
}