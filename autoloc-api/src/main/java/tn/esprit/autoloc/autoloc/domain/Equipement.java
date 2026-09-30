package tn.esprit.autoloc.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String libelle;

    // Étape 21 : côté inverse du ManyToMany (la table de jointure
    // vehicule_equipement est définie dans Vehicule).
    // LAZY par défaut, pas de cascade : chargements et suppressions non liés.
    @ManyToMany(mappedBy = "equipements")
    private List<Vehicule> vehicules = new ArrayList<>();
}