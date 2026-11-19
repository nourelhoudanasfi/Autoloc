package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Client;
import tn.esprit.autoloc.autoloc.domain.Contrat;
import tn.esprit.autoloc.autoloc.domain.Reservation;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

public final class ReservationMapper {

    private ReservationMapper() { }

    public static Reservation toEntity(ReservationRequest dto) {
        Reservation r = new Reservation();
        r.setDateDebut(dto.dateDebut());
        r.setDateFin(dto.dateFin());
        r.setStatut(dto.statut());

        if (dto.vehiculeId() != null) {
            Vehicule v = new Vehicule();
            v.setId(dto.vehiculeId());
            r.setVehicule(v);
        }
        if (dto.clientId() != null) {
            Client c = new Client();
            c.setId(dto.clientId());
            r.setClient(c);
        }
        if (dto.contratId() != null) {
            Contrat ct = new Contrat();
            ct.setId(dto.contratId());
            r.setContrat(ct);
        }
        return r;
    }
}