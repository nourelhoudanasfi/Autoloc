package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal montant;
    private LocalDate datePaiement;

    @Enumerated(EnumType.STRING)
    private ModePaiement modePaiement;

    // Étape 18 : côté "plusieurs" de Contrat -> Paiement (porte la clé contrat_id)
    @ManyToOne
    @JoinColumn(name = "contrat_id")
    private Contrat contrat;
}