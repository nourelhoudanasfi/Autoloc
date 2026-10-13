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

    // Le chargement du contrat charge ses paiements (EAGER),
    // la suppression du contrat supprime ses paiements (ALL)
    @OneToMany(mappedBy = "contrat", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Paiement> paiements = new ArrayList<>();

    // La clé contrat_id est dans la table reservation : ce côté est l'inverse
    @OneToOne(mappedBy = "contrat")
    private Reservation reservation;

    public void addPaiement(Paiement p) {
        paiements.add(p);
        p.setContrat(this);
    }
}