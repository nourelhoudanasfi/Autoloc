package tn.esprit.autoloc.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // JPA Keywords : tarif journalier >= valeur, trié du plus grand au plus petit
    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarifMin);

    // JPQL : l'immatriculation est unique, donc au plus un résultat
    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    Optional<Vehicule> chercherParImmatriculation(@Param("immatriculation") String immatriculation);

    // JPQL : véhicules dont l'agence a un effectif >= valeur
    @Query("SELECT v FROM Vehicule v WHERE v.agence.effectif >= :effectifMin")
    List<Vehicule> chercherParEffectifAgenceMin(@Param("effectifMin") int effectifMin);

    // JPQL : liste des marques, sans doublon, par ordre alphabétique
    @Query("SELECT DISTINCT v.marque FROM Vehicule v WHERE v.marque IS NOT NULL ORDER BY v.marque")
    List<String> listerMarques();

    // JPQL : tarif > moyenne de tous les tarifs, trié du plus grand au plus petit
    @Query("SELECT v FROM Vehicule v "
            + "WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) "
            + "ORDER BY v.tarifJournalier DESC")
    List<Vehicule> chercherTarifSuperieurMoyenne();
}
