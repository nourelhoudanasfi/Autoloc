package tn.esprit.autoloc.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // Nom exact. On retourne une liste pour distinguer, dans le service,
    // les cas "aucune agence" et "plusieurs agences".
    List<Agence> findByNom(String nom);

    // Une partie de l'adresse, sans tenir compte des majuscules/minuscules
    List<Agence> findByAdresseContainingIgnoreCase(String partieAdresse);

    // JPQL : chaque agence avec son nombre de véhicules.
    // LEFT JOIN pour garder aussi les agences sans véhicule (nombre = 0).
    @Query("SELECT new tn.esprit.autoloc.autoloc.repository.AgenceNbVehicules("
            + "a.id, a.nom, a.ville, COUNT(v)) "
            + "FROM Agence a LEFT JOIN a.vehicules v "
            + "GROUP BY a.id, a.nom, a.ville "
            + "ORDER BY a.nom")
    List<AgenceNbVehicules> compterVehiculesParAgence();
}
