package tn.esprit.autoloc.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String libelle;

    // Côté inverse : pas de cascade
    // @JsonIgnore : évite la boucle JSON Equipement <-> Vehicule
    @JsonIgnore
    @ManyToMany(mappedBy = "equipements")
    @Builder.Default
    private Set<Vehicule> vehicules = new HashSet<>();
}