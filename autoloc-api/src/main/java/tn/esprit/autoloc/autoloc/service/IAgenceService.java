package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.domain.Agence;

public interface IAgenceService extends IGenericService<Agence, Long> {

    Agence ajouterEmployes(Long id, Agence agence);
}