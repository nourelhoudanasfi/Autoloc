package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.domain.Vehicule;
import tn.esprit.autoloc.autoloc.service.IVehiculeService;

import java.util.List;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/{vehicule-id}")
    public Vehicule findById(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable("vehicule-id") Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@RequestBody Vehicule entity) {
        return vehiculeService.create(entity);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @PutMapping("/{vehicule-id}")
    public Vehicule update(@PathVariable("vehicule-id") Long id, @RequestBody Vehicule entity) {
        return vehiculeService.update(id, entity);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @DeleteMapping("/{vehicule-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("vehicule-id") Long id) {
        vehiculeService.deleteById(id);
    }
    @Operation(summary = "Désaffecter un véhicule")
    @PutMapping("/desaffecte/{id}")
    public Vehicule desaffecte(@PathVariable Long id) {
        return vehiculeService.desaffecte(id);
    }
    @Operation(summary = "Affecter une agence à un véhicule")
    @PutMapping("/affecte/{vehicule-id}/{agence-id}")
    public Vehicule affecte(@PathVariable("vehicule-id") Long vehiculeId,
                            @PathVariable("agence-id") Long agenceId) {
        return vehiculeService.affecte(vehiculeId, agenceId);
    }
    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/affecte-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule affecteEquipement(@PathVariable("vehicule-id") Long vehiculeId,
                                      @PathVariable("equipement-id") Long equipementId) {
        return vehiculeService.affecteEquipement(vehiculeId, equipementId);
    }
}

