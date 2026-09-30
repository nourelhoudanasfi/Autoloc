package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;

    // Étape 19 : une maintenance concerne un véhicule (porte la clé vehicule_id)
    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    private Vehicule vehicule;
}