package tn.esprit.autoloc.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

import java.util.List;

import static org.junit.jupiter.api.Assertions.fail;

@SpringBootTest
public class AgenceTests {

    @Autowired
    private AgenceRepositoryMock agenceRepository;

    @Test
    public void addAgence() {
        Agence agence = new Agence();
        agence.setNom("Agence ariana");
        agence.setAdresse("1 Rue Hedi");
        agence.setTelephone("71585874");
        agence.setVille("Tunis");

        Vehicule v1 = Vehicule.builder()
                .categorie(CategorieVehicule.SUV)
                .immatriculation("785414TU96")
                .marque("Isuzu")
                .modele("DMax")
                .statut(StatutVehicule.EN_MAINTENANCE)
                .tarifJournalier(100)
                .agence(agence)
                .build();

        Vehicule v2 = Vehicule.builder()
                .categorie(CategorieVehicule.UTILITAIRE)
                .immatriculation("785414TU95")
                .marque("Toyota")
                .modele("Yaris")
                .statut(StatutVehicule.DISPONIBLE)
                .tarifJournalier(80)
                .agence(agence)
                .build();

        agence.getVehicules().add(v1);
        agence.getVehicules().add(v2);

        agenceRepository.save(agence);
    }

    @Test
    @Transactional
    public void loadAgence() {
        List<Agence> agences = agenceRepository.findAll();

        StringBuilder sb = new StringBuilder("\n");
        for (Agence a : agences) {
            sb.append(a.getId()).append(" | ").append(a.getNom()).append("\n");
            sb.append("Vehicules Count : ").append(a.getVehicules().size()).append("\n");
            for (Vehicule v : a.getVehicules()) {
                sb.append("=== ").append(v.getId()).append("|")
                        .append(v.getImmatriculation()).append("\n");
            }
        }

        fail(sb.toString());
    }
}

interface AgenceRepositoryMock extends JpaRepository<Agence, Long> {
}