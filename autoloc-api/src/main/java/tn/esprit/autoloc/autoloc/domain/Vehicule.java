package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(
        name = "uk_vehicule_immatriculation",
        columnNames = "immatriculation"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String immatriculation;
    private String marque;
    private String modele;
    private Integer annee;

    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;

    @Enumerated(EnumType.STRING)
    private StatutVehicule statut;

    private double tarifJournalier;

    // Plusieurs véhicules -> une agence (porte la clé étrangère agence_id)
    @ManyToOne
    @JoinColumn(name = "agence_id")
    private Agence agence;

    // Étape 16 : chargement du véhicule sans ses réservations (LAZY),
    // suppression du véhicule = suppression de ses réservations (REMOVE)
    @OneToMany(mappedBy = "vehicule", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @Builder.Default
    private List<Reservation> reservations = new ArrayList<>();

    // Étape 21 : ManyToMany, chargements et suppressions non liés
    // (LAZY par défaut, pas de cascade). Crée la table vehicule_equipement.
    @ManyToMany
    @JoinTable(name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id"))
    @Builder.Default
    private List<Equipement> equipements = new ArrayList<>();
}