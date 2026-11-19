package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Employe;

public final class EmployeMapper {

    private EmployeMapper() { }

    public static Employe toEntity(EmployeRequest dto) {
        Employe e = new Employe();
        e.setNom(dto.nom());
        e.setPrenom(dto.prenom());
        e.setRole(dto.role());
        return e;
    }
}