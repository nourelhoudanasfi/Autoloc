package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Contrat;

public final class ContratMapper {

    private ContratMapper() { }

    public static Contrat toEntity(ContratRequest dto) {
        Contrat c = new Contrat();
        c.setDateSignature(dto.dateSignature());
        c.setMontantTotal(dto.montantTotal());
        c.setValide(dto.valide());
        return c;
    }
}