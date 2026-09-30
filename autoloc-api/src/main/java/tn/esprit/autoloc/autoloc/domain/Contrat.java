package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;

    // Étape 18 : le chargement du contrat charge ses paiements (EAGER).
    // La clé contrat_id est dans la table paiement.
    @OneToMany(mappedBy = "contrat", fetch = FetchType.EAGER)
    private List<Paiement> paiements = new ArrayList<>();

    // Étape 20 : la clé contrat_id est dans la table reservation,
    // donc ce côté est l'inverse (mappedBy).
    @OneToOne(mappedBy = "contrat")
    private Reservation reservation;
}