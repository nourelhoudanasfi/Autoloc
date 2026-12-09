package tn.esprit.autoloc.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.calcul.OffreStrategy;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.autoloc.domain.Vehicule;
import tn.esprit.autoloc.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private static final ZoneId ZONE = ZoneId.of("Africa/Tunis");
    private static final DateTimeFormatter FORMAT_IMMATRICULATION = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final BigDecimal TARIF_PAR_DEFAUT = new BigDecimal("50.00");

    private final IVehiculeRepository vehiculeRepository;
    private final Map<String, OffreStrategy> strategies;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    public VehiculeServiceImpl(IVehiculeRepository repository,
                               Map<String, OffreStrategy> strategies,
                               IAgenceRepository agenceRepository,
                               IEquipementRepository equipementRepository) {
        super(repository);
        this.vehiculeRepository = repository;
        this.strategies = strategies;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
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
    public List<Vehicule> findByTarifMin(BigDecimal tarifMin) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarifMin);
    }

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return vehiculeRepository.chercherParImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(
                        getEntityName(), "l'immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findByEffectifAgenceMin(int effectifMin) {
        return vehiculeRepository.chercherParEffectifAgenceMin(effectifMin);
    }

    @Override
    public List<String> listerMarques() {
        return vehiculeRepository.listerMarques();
    }

    @Override
    public List<Vehicule> findTarifSuperieurMoyenne() {
        return vehiculeRepository.chercherTarifSuperieurMoyenne();
    }

    // Véhicule par défaut : l'immatriculation contient la date et l'heure courantes
    // (ex. DEF-20261209-091530), ce qui la rend unique même si on en crée plusieurs le même jour.
    @Override
    public Vehicule ajouterVehiculeParDefaut() {
        String immatriculation = "DEF-" + LocalDateTime.now(ZONE).format(FORMAT_IMMATRICULATION);

        Vehicule vehicule = Vehicule.builder()
                .immatriculation(immatriculation)
                .marque("Par défaut")
                .modele("Par défaut")
                .categorie(CategorieVehicule.CITADINE)
                .tarifJournalier(TARIF_PAR_DEFAUT)
                .statut(StatutVehicule.DISPONIBLE)
                .build();

        return create(vehicule);
    }

    @Override
    public double calculTarif(Vehicule vehicule, int jours) {
        return vehicule.getTarifJournalier().doubleValue() * jours;
    }

    @Override
    public double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre) {
        String nomStrategie = switch (offre) {
            case STANDARD -> "standard";
            case WEEKEND -> "weekend";
            case LONGUE_DUREE -> "longueDuree";
        };
        return strategies.get(nomStrategie)
                .calculer(vehicule.getTarifJournalier().doubleValue(), nbJours);
    }

    @Override
    public Vehicule desaffecte(Long id) {
        var vehicule = findById(id);

        vehicule.setAgence(null);
        return repository.save(vehicule);
    }

    @Override
    public Vehicule affecte(Long vehiculeId, Long agenceId) {
        var vehicule = findById(vehiculeId);
        var agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new RuntimeException("Agence introuvable avec l'identifiant " + agenceId));

        vehicule.setAgence(agence);
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecteEquipement(Long vehiculeId, Long equipementId) {
        var vehicule = findById(vehiculeId);
        var equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable avec l'identifiant " + equipementId));

        vehicule.getEquipements().add(equipement);
        return repository.save(vehicule);
    }
}