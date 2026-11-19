package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Vehicule;

public final class VehiculeMapper {

    private VehiculeMapper() { }

    public static Vehicule toEntity(VehiculeRequest dto) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(dto.immatriculation());
        v.setMarque(dto.marque());
        v.setModele(dto.modele());
        v.setCategorie(dto.categorie());
        v.setTarifJournalier(dto.tarifJournalier());
        v.setStatut(dto.statut());
        return v;
    }
}