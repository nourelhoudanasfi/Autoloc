package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.autoloc.web.dto.MaintenanceDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.MaintenanceMapper;
import tn.esprit.autoloc.autoloc.web.dto.MaintenanceRequest;

import java.util.List;

@Tag(name = "Maintenances", description = "Gestion des maintenances")
@RestController
@AllArgsConstructor
@RequestMapping("/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;
    private final MaintenanceDtoMapper maintenanceDtoMapper;

    @Operation(summary = "Lister les maintenances")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<MaintenanceDTO> findAll() {
        return maintenanceDtoMapper.toDtoList(maintenanceService.findAll());
    }

    @Operation(summary = "Consulter une maintenance par son identifiant")
    @ApiResponse(responseCode = "200", description = "Maintenance trouvée")
    @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @GetMapping("/{maintenance-id}")
    public MaintenanceDTO findById(
            @Parameter(description = "Identifiant de la maintenance")
            @PathVariable("maintenance-id") Long id) {
        return maintenanceDtoMapper.toDto(maintenanceService.findById(id));
    }

    @Operation(summary = "Ajouter une maintenance")
    @ApiResponse(responseCode = "201", description = "Maintenance créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceRequest request) {
        return maintenanceDtoMapper.toDto(maintenanceService.create(MaintenanceMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier une maintenance")
    @ApiResponse(responseCode = "200", description = "Maintenance modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @PutMapping("/{maintenance-id}")
    public MaintenanceDTO update(@PathVariable("maintenance-id") Long id,
                                 @Valid @RequestBody MaintenanceRequest request) {
        return maintenanceDtoMapper.toDto(maintenanceService.update(id, MaintenanceMapper.toEntity(request)));
    }

    @Operation(summary = "Supprimer une maintenance")
    @ApiResponse(responseCode = "204", description = "Maintenance supprimée")
    @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @DeleteMapping("/{maintenance-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("maintenance-id") Long id) {
        maintenanceService.deleteById(id);
    }
}
