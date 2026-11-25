package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.domain.Vehicule;
import tn.esprit.autoloc.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.autoloc.web.dto.VehiculeMapper;
import tn.esprit.autoloc.autoloc.web.dto.VehiculeRequest;

import java.util.List;
@SuppressWarnings("java:S4684")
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
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{vehicule-id}")
    public Vehicule findById(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable("vehicule-id") Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@RequestBody VehiculeRequest request) {
        return vehiculeService.create(VehiculeMapper.toEntity(request));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @PutMapping("/{vehicule-id}")
    public Vehicule update(@PathVariable("vehicule-id") Long id,
                           @RequestBody VehiculeRequest request) {
        return vehiculeService.update(id, VehiculeMapper.toEntity(request));
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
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