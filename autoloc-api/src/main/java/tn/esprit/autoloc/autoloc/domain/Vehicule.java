package tn.esprit.autoloc.autoloc.domain;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vehicule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String marque;

    @Column(nullable = false)
    private String modele;

    private String immatriculation;

    private int annee;

    private double tarifJournalier;

    @Enumerated(EnumType.STRING)
    private StatutVehicule statut;

    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;
}