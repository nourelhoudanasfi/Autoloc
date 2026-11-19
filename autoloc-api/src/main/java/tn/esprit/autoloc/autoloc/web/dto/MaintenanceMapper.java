package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.Maintenance;

public final class MaintenanceMapper {

    private MaintenanceMapper() { }

    public static Maintenance toEntity(MaintenanceRequest dto) {
        Maintenance m = new Maintenance();
        m.setDateDebut(dto.dateDebut());
        m.setDateFin(dto.dateFin());
        m.setDescription(dto.description());
        return m;
    }
}