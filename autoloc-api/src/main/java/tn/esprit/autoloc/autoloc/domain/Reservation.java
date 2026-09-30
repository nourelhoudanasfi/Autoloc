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

    // Étape 16 : côté "plusieurs" de Vehicule -> Reservation (porte vehicule_id)
    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    private Vehicule vehicule;

    // Étape 16 : côté "plusieurs" de Client -> Reservation (porte client_id)
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    // Étape 20 : la clé contrat_id est dans la table reservation
    @OneToOne
    @JoinColumn(name = "contrat_id")
    private Contrat contrat;
}