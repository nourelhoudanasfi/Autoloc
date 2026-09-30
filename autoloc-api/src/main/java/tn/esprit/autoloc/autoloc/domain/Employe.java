package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    @Enumerated(EnumType.STRING)
    private RoleEmploye role;

    // Étape 16 : côté "plusieurs" de Agence -> Employe (porte la clé agence_id).
    // Pas de cascade : supprimer une agence ne supprime pas ses employés.
    @ManyToOne
    @JoinColumn(name = "agence_id")
    private Agence agence;
}