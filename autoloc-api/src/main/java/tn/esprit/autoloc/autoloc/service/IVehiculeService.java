package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.calcul




        .VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Vehicule vehicule, int jours);

    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);

    Vehicule desaffecte(Long id);
    Vehicule affecte(Long vehiculeId, Long agenceId);
    Vehicule affecteEquipement(Long vehiculeId, Long equipementId);

    List<Vehicule> findByTarifMin(BigDecimal tarifMin);

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByEffectifAgenceMin(int effectifMin);

    List<String> listerMarques();

    List<Vehicule> findTarifSuperieurMoyenne();

    Vehicule ajouterVehiculeParDefaut();
}