package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.repository.AgenceNbVehicules;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long> {

    Agence ajouterEmployes(Long id, Agence agence);

    Agence findByNom(String nom);

    List<Agence> findByAdresse(String partieAdresse);

    List<AgenceNbVehicules> findAgencesAvecNbVehicules();

    void checkEffectif();

}