package tn.esprit.autoloc.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.autoloc.domain.*;
import tn.esprit.autoloc.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.autoloc.service.IAgenceService;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

@SpringBootTest
class AgenceRepositoryTest {

    @Autowired
    AgenceRepositoryMock basicAgenceRepository;

    @Autowired
    IAgenceRepository fullAgenceRepository;

    // Étape 12 (atelier 5) : service injecté par son interface
    @Autowired
    IAgenceService agenceService;

    private void addAgence(CrudRepository<Agence, Long> repository) {
        int suffixe = Math.abs((int) System.currentTimeMillis());

        Agence agence = Agence.builder()
                .nom("AutoLoc Tunis Centre")
                .ville("Tunis")
                .adresse("12 Avenue Habib Bourguiba")
                .telephone("71000000")
                .build();

        Vehicule v1 = Vehicule.builder()
                .immatriculation("123 TUN " + suffixe)
                .marque("Renault")
                .modele("Clio")
                .categorie(CategorieVehicule.CITADINE)
                .tarifJournalier(new BigDecimal("80.00"))
                .statut(StatutVehicule.DISPONIBLE)
                .build();

        Vehicule v2 = Vehicule.builder()
                .immatriculation("234 TUN " + suffixe)
                .marque("Peugeot")
                .modele("3008")
                .categorie(CategorieVehicule.SUV)
                .tarifJournalier(new BigDecimal("150.00"))
                .statut(StatutVehicule.DISPONIBLE)
                .build();

        agence.addVehicule(v1);
        agence.addVehicule(v2);

        repository.save(agence);
    }

    @Test
    void basicAddAgence() {
        addAgence(basicAgenceRepository);
    }

    @Test
    void fullAddAgence() {
        addAgence(fullAgenceRepository);
    }

    private void loadAgence(CrudRepository<Agence, Long> repository, String typeDepot) {
        StringBuilder sb = new StringBuilder("\n");
        sb.append("Type de dépôt : ").append(typeDepot).append("\n");
        for (Agence a : repository.findAll()) {
            sb.append("Agence id=").append(a.getId())
                    .append(", nom=").append(a.getNom())
                    .append(", nb vehicules=").append(a.getVehicules().size())
                    .append("\n");
            for (Vehicule v : a.getVehicules()) {
                sb.append("   Vehicule id=").append(v.getId())
                        .append(", immatriculation=").append(v.getImmatriculation())
                        .append("\n");
            }
        }
        fail(sb.toString());
    }

    @Test
    void basicLoadAgence() {
        loadAgence(basicAgenceRepository, "CrudRepository (basic)");
    }

    @Test
    void fullLoadAgence() {
        loadAgence(fullAgenceRepository, "JpaRepository (full)");
    }

    @Test
    void loadSortedAgences() {
        StringBuilder sb = new StringBuilder("\n");

        List<Agence> agences = fullAgenceRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));

        for (Agence a : agences) {
            sb.append("Agence id=").append(a.getId())
                    .append(", nom=").append(a.getNom())
                    .append("\n");
        }

        fail(sb.toString());
    }

    // Le code dupliqué avec loadSortedAgences est volontaire
    @Test
    void loadPagedAgences() {
        StringBuilder sb = new StringBuilder("\n");

        Pageable pageable = PageRequest.of(0, 2, Sort.by(Sort.Direction.DESC, "id"));
        Page<Agence> page = fullAgenceRepository.findAll(pageable);

        sb.append("Total pages : ").append(page.getTotalPages()).append("\n");
        sb.append("Page en cours : ").append(page.getNumber()).append("\n");

        for (Agence a : page.getContent()) {
            sb.append("Agence id=").append(a.getId())
                    .append(", nom=").append(a.getNom())
                    .append("\n");
        }

        fail(sb.toString());
    }

    // Étape 13 (atelier 5) : test de la création via le service
    @Test
    void createAgence() {
        Agence agence = Agence.builder()
                .nom("Agence Service")
                .ville("Tunis")
                .adresse("5 Avenue Habib Bourguiba")
                .telephone("71000001")
                .build();   // id non renseigné, sinon IllegalArgumentException

        Agence saved = agenceService.create(agence);

        assertNotNull(saved.getId());
    }
}

// Étape 11 (atelier 5) : annotation de bean la plus appropriée pour un dépôt
@Repository
interface AgenceRepositoryMock extends CrudRepository<Agence, Long> {
}