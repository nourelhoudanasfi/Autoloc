package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.service.IAgenceService;
import tn.esprit.autoloc.autoloc.service.ISimulationService;
import tn.esprit.autoloc.autoloc.web.dto.AgenceMapper;
import tn.esprit.autoloc.autoloc.web.dto.AgenceRequest;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RestController
@AllArgsConstructor
@RequestMapping("/agences")
@SuppressWarnings("java:S4684")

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
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{agence-id}")
    public Agence findById(
            @Parameter(description = "Identifiant de l'agence")
            @PathVariable("agence-id") Long id) {
        return agenceService.findById(id);
    }

    @Operation(summary = "Ajouter une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@RequestBody AgenceRequest request) {
        return agenceService.create(AgenceMapper.toEntity(request));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @PutMapping("/{agence-id}")
    public Agence update(@PathVariable("agence-id") Long id, @RequestBody AgenceRequest request) {
        return agenceService.update(id, AgenceMapper.toEntity(request));
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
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

    @Operation(summary = "Mettre à jour une agence et ajouter des employés")
    @PutMapping("/{agence-id}/employes")
    public Agence ajouterEmployes(@PathVariable("agence-id") Long id,
                                  @RequestBody AgenceRequest request) {
        return agenceService.ajouterEmployes(id, AgenceMapper.toEntity(request));
    }
}