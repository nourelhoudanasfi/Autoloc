package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.autoloc.repository.AgenceNbVehicules;
import tn.esprit.autoloc.autoloc.service.IAgenceService;
import tn.esprit.autoloc.autoloc.service.ISimulationService;
import tn.esprit.autoloc.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.autoloc.web.dto.AgenceDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.AgenceMapper;
import tn.esprit.autoloc.autoloc.web.dto.AgenceRequest;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RestController
@AllArgsConstructor
@RequestMapping("/agences")
public class AgenceController {

    private final IAgenceService agenceService;
    private final ISimulationService simulationService;
    private final AgenceDtoMapper agenceDtoMapper;

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<AgenceDTO> findAll() {
        return agenceDtoMapper.toDtoList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence par son identifiant")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{agence-id}")
    public AgenceDTO findById(
            @Parameter(description = "Identifiant de l'agence")
            @PathVariable("agence-id") Long id) {
        return agenceDtoMapper.toDto(agenceService.findById(id));
    }

    @Operation(summary = "Rechercher une agence par son nom exact")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Aucune agence avec ce nom")
    @ApiResponse(responseCode = "409", description = "Plusieurs agences avec ce nom")
    @GetMapping("/par-nom")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return agenceDtoMapper.toDto(agenceService.findByNom(nom));
    }

    @Operation(summary = "Rechercher les agences dont l'adresse contient un texte")
    @ApiResponse(responseCode = "200", description = "Liste retournée (éventuellement vide)")
    @GetMapping("/par-adresse")
    public List<AgenceDTO> findByAdresse(@RequestParam String adresse) {
        return agenceDtoMapper.toDtoList(agenceService.findByAdresse(adresse));
    }

    @Operation(summary = "Lister les agences avec leur effectif, leur nombre de véhicules et d'employés (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping("/nb-vehicules")
    public List<AgenceNbVehicules> findAgencesAvecNbVehicules() {
        return agenceService.findAgencesAvecNbVehicules();
    }

    @Operation(summary = "Ajouter une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceRequest request) {
        return agenceDtoMapper.toDto(agenceService.create(AgenceMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @PutMapping("/{agence-id}")
    public AgenceDTO update(@PathVariable("agence-id") Long id, @Valid @RequestBody AgenceRequest request) {
        return agenceDtoMapper.toDto(agenceService.update(id, AgenceMapper.toEntity(request)));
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
    public AgenceDTO ajouterEmployes(@PathVariable("agence-id") Long id,
                                     @Valid @RequestBody AgenceRequest request) {
        return agenceDtoMapper.toDto(agenceService.ajouterEmployes(id, AgenceMapper.toEntity(request)));
    }

}