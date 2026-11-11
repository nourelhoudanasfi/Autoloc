package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.service.IAgenceService;
import tn.esprit.autoloc.autoloc.service.ISimulationService;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RestController
@AllArgsConstructor
@RequestMapping("/agences")
public class AgenceController {

    IAgenceService agenceService;
    ISimulationService simulationService;

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @Operation(summary = "Consulter une agence par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/{agence-id}")
    public Agence findById(
            @Parameter(description = "Identifiant de l'agence")
            @PathVariable("agence-id") Long id) {
        return agenceService.findById(id);
    }

    @Operation(summary = "Ajouter une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@RequestBody Agence a) {
        return agenceService.create(a);
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifiée"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @PutMapping("/{agence-id}")
    public Agence update(@PathVariable("agence-id") Long id, @RequestBody Agence a) {
        return agenceService.update(id, a);
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprimée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @DeleteMapping("/{agence-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("agence-id") Long id) {
        agenceService.deleteById(id);
    }

    @Operation(summary = "Simuler le total des tarifs des véhicules d'une agence")
    @GetMapping(value = "/{agence-id}/simulation", produces = "text/plain;charset=UTF-8")
    public String simuler(@PathVariable("agence-id") Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulationService.simuler(agenceService.findById(id), jours, offre);
    }

    // Étape 12 : mise à jour de l'agence + ajout d'employés
    @Operation(summary = "Mettre à jour une agence et ajouter des employés")
    @PutMapping("/{agence-id}/employes")
    public Agence ajouterEmployes(@PathVariable("agence-id") Long id, @RequestBody Agence a) {
        return agenceService.ajouterEmployes(id, a);
    }
}