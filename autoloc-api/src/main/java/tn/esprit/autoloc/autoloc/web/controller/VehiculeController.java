package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.autoloc.web.dto.VehiculeDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.VehiculeMapper;
import tn.esprit.autoloc.autoloc.web.dto.VehiculeRequest;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeDtoMapper vehiculeDtoMapper;

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeDtoMapper.toDtoList(vehiculeService.findAll());
    }

    @Operation(summary = "Consulter un véhicule par son identifiant")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{vehicule-id}")
    public VehiculeDTO findById(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable("vehicule-id") Long id) {
        return vehiculeDtoMapper.toDto(vehiculeService.findById(id));
    }

    @Operation(summary = "Lister les véhicules dont le tarif journalier est supérieur ou égal à une valeur (tri décroissant)")
    @ApiResponse(responseCode = "200", description = "Liste retournée (éventuellement vide)")
    @GetMapping("/tarif-min")
    public List<VehiculeDTO> findByTarifMin(@RequestParam BigDecimal valeur) {
        return vehiculeDtoMapper.toDtoList(vehiculeService.findByTarifMin(valeur));
    }

    @Operation(summary = "Consulter un véhicule par son immatriculation (JPQL)")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Aucun véhicule avec cette immatriculation")
    @GetMapping("/par-immatriculation")
    public VehiculeDTO findByImmatriculation(@RequestParam String immatriculation) {
        return vehiculeDtoMapper.toDto(vehiculeService.findByImmatriculation(immatriculation));
    }

    @Operation(summary = "Lister les véhicules dont l'agence a un effectif supérieur ou égal à une valeur (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée (éventuellement vide)")
    @GetMapping("/effectif-agence-min")
    public List<VehiculeDTO> findByEffectifAgenceMin(@RequestParam int effectif) {
        return vehiculeDtoMapper.toDtoList(vehiculeService.findByEffectifAgenceMin(effectif));
    }

    @Operation(summary = "Lister les marques des véhicules, sans doublon (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping("/marques")
    public List<String> listerMarques() {
        return vehiculeService.listerMarques();
    }

    @Operation(summary = "Lister les véhicules dont le tarif est supérieur à la moyenne, tri décroissant (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée (éventuellement vide)")
    @GetMapping("/tarif-superieur-moyenne")
    public List<VehiculeDTO> findTarifSuperieurMoyenne() {
        return vehiculeDtoMapper.toDtoList(vehiculeService.findTarifSuperieurMoyenne());
    }

    @Operation(summary = "Ajouter un véhicule par défaut (immatriculation basée sur la date courante)")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @PostMapping("/defaut")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO ajouterVehiculeParDefaut() {
        return vehiculeDtoMapper.toDto(vehiculeService.ajouterVehiculeParDefaut());
    }

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeRequest request) {
        return vehiculeDtoMapper.toDto(vehiculeService.create(VehiculeMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @PutMapping("/{vehicule-id}")
    public VehiculeDTO update(@PathVariable("vehicule-id") Long id,
                              @Valid @RequestBody VehiculeRequest request) {
        return vehiculeDtoMapper.toDto(vehiculeService.update(id, VehiculeMapper.toEntity(request)));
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
    public VehiculeDTO desaffecte(@PathVariable Long id) {
        return vehiculeDtoMapper.toDto(vehiculeService.desaffecte(id));
    }

    @Operation(summary = "Affecter une agence à un véhicule")
    @PutMapping("/affecte/{vehicule-id}/{agence-id}")
    public VehiculeDTO affecte(@PathVariable("vehicule-id") Long vehiculeId,
                               @PathVariable("agence-id") Long agenceId) {
        return vehiculeDtoMapper.toDto(vehiculeService.affecte(vehiculeId, agenceId));
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/affecte-equipement/{vehicule-id}/{equipement-id}")
    public VehiculeDTO affecteEquipement(@PathVariable("vehicule-id") Long vehiculeId,
                                         @PathVariable("equipement-id") Long equipementId) {
        return vehiculeDtoMapper.toDto(vehiculeService.affecteEquipement(vehiculeId, equipementId));
    }
}
