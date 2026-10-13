package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    private StatutReservation statut;

    // Étape 16 : côté "plusieurs" de Vehicule -> Reservation
    @ManyToOne
    private Vehicule vehicule;

    // Étape 16 : côté "plusieurs" de Client -> Reservation
    @ManyToOne
    private Client client;

    // Étape 20 : la clé est dans la table reservation (côté propriétaire)
    @OneToOne
    private Contrat contrat;
}