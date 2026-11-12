package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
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

    // Côté "plusieurs" de Agence -> Employe
    // Pas de cascade : supprimer une agence ne supprime pas ses employés.
    @ManyToOne
    private Agence agence;

    // Étape 10 : symétrie Agence <-> Employe depuis le côté employé
    public void affecterA(Agence nouvelle) {
        if (this.agence != null) {
            this.agence.getEmployes().remove(this);
        }
        this.agence = nouvelle;
        if (nouvelle != null) {
            nouvelle.getEmployes().add(this);
        }
    }
}