package tn.esprit.autoloc.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autoloc.domain.Contrat;

import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    // JPQL : contrats signés pendant l'année en cours
    @Query("SELECT c FROM Contrat c "
            + "WHERE EXTRACT(YEAR FROM c.dateSignature) = EXTRACT(YEAR FROM CURRENT_DATE) "
            + "ORDER BY c.dateSignature")
    List<Contrat> chercherSignesAnneeEnCours();
}
