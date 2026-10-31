package tn.esprit.autoloc.autoloc.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.io.ConsoleReport;            // <- ajouté
import tn.esprit.autoloc.autoloc.io.ReportWriter;             // <- ajouté
import tn.esprit.autoloc.autoloc.io.ReportWriterFactory;      // <- ajouté
import tn.esprit.autoloc.autoloc.repository.IAgenceRepository;

@Service
@Primary
@ConsoleReport                                                // <- ajouté
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceService, ISimulationService {

    private final IVehiculeService vehiculeService;

    public AgenceServiceImpl(IAgenceRepository repository, IVehiculeService vehiculeService) {
        super(repository);
        this.vehiculeService = vehiculeService;
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence agence) {
        return agence.getId();
    }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agence != null
                && !Utils.isNotEmpty(agence.getNom())
                && !Utils.isNotEmpty(agence.getVille())
                && !Utils.isNotEmpty(agence.getAdresse())
                && !Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public boolean hasVehicules(Long id) {
        return findById(id).getVehicules().size() > 0;
    }

    @Override
    public void deleteById(Long id) {
        findById(id).getVehicules().forEach(v -> v.setAgence(null));
        super.deleteById(id);
    }

    // Étape 14 : simulation avec ReportWriter (Factory + Decorator)
    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        ReportWriter writer = ReportWriterFactory.create(getClass());

        writer.writeHeader("Id : " + agence.getId() + ", Nom : " + agence.getNom()
                + ", Tél : " + agence.getTelephone() + "\n");

        double total = 0.0;
        for (var v : agence.getVehicules()) {
            total += vehiculeService.calculTarif(v, nbJours, offre);
        }

        writer.writeTotal(total);
        return writer.getReport();
    }
}