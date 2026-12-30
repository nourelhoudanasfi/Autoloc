package tn.esprit.autoloc.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {


    List<Agence> findByNom(String nom);

    // Une partie de l'adresse, sans tenir compte des majuscules/minuscules
    List<Agence> findByAdresseContainingIgnoreCase(String partieAdresse);

    @Query("SELECT new tn.esprit.autoloc.autoloc.repository.AgenceNbVehicules("
            + "a.id, a.nom, a.ville, COALESCE(a.effectif, 0), COUNT(DISTINCT v.id), COUNT(DISTINCT e.id)) "
            + "FROM Agence a LEFT JOIN a.vehicules v LEFT JOIN a.employes e "
            + "GROUP BY a.id, a.nom, a.ville, a.effectif "
            + "ORDER BY a.nom")
    List<AgenceNbVehicules> findAgencesAvecNbVehicules();
}
