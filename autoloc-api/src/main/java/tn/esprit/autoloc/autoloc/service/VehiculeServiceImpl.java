package tn.esprit.autoloc.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.calcul.OffreStrategy;          // <- ajouté
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Vehicule;
import tn.esprit.autoloc.autoloc.repository.IVehiculeRepository;

import java.util.Map;                                            // <- ajouté

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private final Map<String, OffreStrategy> strategies;         // <- ajouté

    public VehiculeServiceImpl(IVehiculeRepository repository,
                               Map<String, OffreStrategy> strategies) {   // <- paramètre ajouté
        super(repository);
        this.strategies = strategies;                            // <- ajouté
    }

    @Override
    protected String getEntityName() {
        return "Vehicule";
    }

    @Override
    protected Long getId(Vehicule v) {
        return v.getId();
    }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
    }

    @Override
    public boolean check(Vehicule v, boolean isNew) {
        return v != null
                && !Utils.isNotEmpty(v.getImmatriculation())
                && !Utils.isNotEmpty(v.getMarque())
                && !Utils.isNotEmpty(v.getModele())
                && v.getCategorie() != null
                && v.getStatut() != null
                && v.getTarifJournalier() != null;
    }

    @Override
    public boolean hasVehicules(Long id) {
        return false;
    }

    @Override
    public double calculTarif(Vehicule vehicule, int jours) {
        return vehicule.getTarifJournalier().doubleValue() * jours;
    }

    @Override
    public double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre) {
        return strategies.get(offre.name())
                .calculer(vehicule.getTarifJournalier().doubleValue(), nbJours);   // <- remplacé
    }
}