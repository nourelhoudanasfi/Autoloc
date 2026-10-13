package tn.esprit.autoloc.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.autoloc.domain.*;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.fail;

@SpringBootTest
class AgenceRepositoryTest {

    @Autowired
    AgenceRepositoryMock agenceRepository;

    @Test
    void addAgence() {
        Agence agence = Agence.builder()
                .nom("AutoLoc Tunis Centre")
                .ville("Tunis")
                .adresse("12 Avenue Habib Bourguiba")
                .telephone("71000000")
                .build();

        Vehicule v1 = Vehicule.builder()
                .immatriculation("123 TUN 4567")
                .marque("Renault")
                .modele("Clio")
                .categorie(CategorieVehicule.CITADINE)
                .tarifJournalier(new BigDecimal("80.00"))
                .statut(StatutVehicule.DISPONIBLE)
                .build();

        Vehicule v2 = Vehicule.builder()
                .immatriculation("234 TUN 8901")
                .marque("Peugeot")
                .modele("3008")
                .categorie(CategorieVehicule.SUV)
                .tarifJournalier(new BigDecimal("150.00"))
                .statut(StatutVehicule.DISPONIBLE)
                .build();

        agence.addVehicule(v1);
        agence.addVehicule(v2);

        agenceRepository.save(agence);
    }

    @Test
    void loadAgence() {
        StringBuilder sb = new StringBuilder("\n");
        for (Agence a : agenceRepository.findAll()) {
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
        fail(sb.toString()); // assertion qui échoue toujours, pour afficher le résultat
    }
}

interface AgenceRepositoryMock extends CrudRepository<Agence, Long> {
}