package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Equipement;

public final class EquipementMapper {

    private EquipementMapper() { }

    public static Equipement toEntity(EquipementRequest dto) {
        Equipement e = new Equipement();
        e.setLibelle(dto.libelle());
        return e;
    }
}