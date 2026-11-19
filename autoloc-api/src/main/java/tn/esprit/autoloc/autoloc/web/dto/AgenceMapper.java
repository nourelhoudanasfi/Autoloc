package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Agence;

public final class AgenceMapper {

    private AgenceMapper() { }

    public static Agence toEntity(AgenceRequest dto) {
        Agence a = new Agence();
        a.setNom(dto.nom());
        a.setVille(dto.ville());
        a.setAdresse(dto.adresse());
        a.setTelephone(dto.telephone());
        if (dto.employes() != null) {
            for (EmployeRequest er : dto.employes()) {
                a.getEmployes().add(EmployeMapper.toEntity(er));
            }
        }
        return a;
    }
}