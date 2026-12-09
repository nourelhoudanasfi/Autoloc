package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.domain.Contrat;

import java.util.List;

public interface IContratService extends IGenericService<Contrat, Long> {

    List<Contrat> findSignesAnneeEnCours();
}
