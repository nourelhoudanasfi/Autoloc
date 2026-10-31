package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Agence;

public interface ISimulationService {

    String simuler(Agence agence, int nbJours, VehiculeOffre offre);
}