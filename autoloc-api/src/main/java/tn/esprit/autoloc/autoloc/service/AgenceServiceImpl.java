package tn.esprit.autoloc.autoloc.service;

import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.domain.Employe;
import tn.esprit.autoloc.autoloc.io.AgenceReporterFactory;
import tn.esprit.autoloc.autoloc.io.IAgenceReporter;
import tn.esprit.autoloc.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.autoloc.io.ReportType;
import tn.esprit.autoloc.autoloc.repository.AgenceNbVehicules;
import tn.esprit.autoloc.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
@Primary
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceService, ISimulationService {

    private final IAgenceRepository agenceRepository;
    private final IVehiculeService vehiculeService;
    private final IEmployeService employeService;

    public AgenceServiceImpl(IAgenceRepository repository,
                             IVehiculeService vehiculeService,
                             IEmployeService employeService) {
        super(repository);
        this.agenceRepository = repository;
        this.vehiculeService = vehiculeService;
        this.employeService = employeService;
    }

    @Override
    public Agence findByNom(String nom) {
        return Utils.uniqueResult(agenceRepository.findByNom(nom), getEntityName(), "le nom", nom);
    }

    @Override
    public List<Agence> findByAdresse(String partieAdresse) {
        return agenceRepository.findByAdresseContainingIgnoreCase(partieAdresse);
    }

    @Override
    public List<AgenceNbVehicules> findAgencesAvecNbVehicules() {
        return agenceRepository.findAgencesAvecNbVehicules();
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
        return !findById(id).getVehicules().isEmpty();
    }

    @Override
    public void deleteById(Long id) {
        findById(id).getVehicules().forEach(v -> v.setAgence(null));
        super.deleteById(id);
    }

    @Override
    @ReportBehavior(type = ReportType.STRING)
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);

        reporter.putHeader("Id : " + agence.getId() + ", Nom : " + agence.getNom()
                + ", Tél : " + agence.getTelephone() + "\n");

        double total = 0.0;
        for (var v : agence.getVehicules()) {
            total += vehiculeService.calculTarif(v, nbJours, offre);
        }

        reporter.putTarif("Total : " + total + "\n");
        return reporter.getString();
    }

    // Rapport périodique : compare l'effectif déclaré au nombre réel d'employés
    @Override
    @Scheduled(fixedRate = 15000)
    @ReportBehavior(type = ReportType.LOGGER)
    public void checkEffectif() {
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);
        reporter.putHeader("vérifications de l'effectif en cours");

        for (AgenceNbVehicules agence : agenceRepository.findAgencesAvecNbVehicules()) {
            if (agence.nbEmployes() != agence.effectif()) {
                reporter.putEffectif("Incohérence agence " + agence.idAgence()
                        + " (" + agence.nom() + ") : "
                        + "effectif déclaré = " + agence.effectif()
                        + ", employés réels = " + agence.nbEmployes());
            }
        }
    }

    // Étape 12 + correction étape 17 : tout ou rien
    @Override
    @Transactional
    public Agence ajouterEmployes(Long id, Agence source) {
        // 1. mettre à jour l'agence d'abord
        Agence agence = update(id, source);

        // effectif déjà enregistré (setFields ne le modifie pas)
        int effectifAvant = agence.getEffectif() == null ? 0 : agence.getEffectif();

        // 2. insérer les employés avec le service des employés
        List<Employe> nouveaux = source.getEmployes() == null
                ? List.of() : source.getEmployes();
        for (Employe e : nouveaux) {
            e.setAgence(agence);
            employeService.create(e);
        }

        // 3. ajouter le nombre d'employés insérés à l'effectif existant
        agence.setEffectif(effectifAvant + nouveaux.size());
        return repository.save(agence);
    }
}