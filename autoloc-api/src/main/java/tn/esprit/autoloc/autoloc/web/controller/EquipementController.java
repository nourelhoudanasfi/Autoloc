package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IEquipementService;
import tn.esprit.autoloc.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.autoloc.web.dto.EquipementDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.EquipementMapper;
import tn.esprit.autoloc.autoloc.web.dto.EquipementRequest;

import java.util.List;

@Tag(name = "Équipements", description = "Gestion des équipements")
@RestController
@AllArgsConstructor
@RequestMapping("/equipements")
public class EquipementController {

    private final IEquipementService equipementService;
    private final EquipementDtoMapper equipementDtoMapper;

    @Operation(summary = "Lister les équipements")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<EquipementDTO> findAll() {
        return equipementDtoMapper.toDtoList(equipementService.findAll());
    }

    @Operation(summary = "Consulter un équipement par son identifiant")
    @ApiResponse(responseCode = "200", description = "Équipement trouvé")
    @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    @GetMapping("/{equipement-id}")
    public EquipementDTO findById(
            @Parameter(description = "Identifiant de l'équipement")
            @PathVariable("equipement-id") Long id) {
        return equipementDtoMapper.toDto(equipementService.findById(id));
    }

    @Operation(summary = "Ajouter un équipement")
    @ApiResponse(responseCode = "201", description = "Équipement créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO create(@Valid @RequestBody EquipementRequest request) {
        return equipementDtoMapper.toDto(equipementService.create(EquipementMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier un équipement")
    @ApiResponse(responseCode = "200", description = "Équipement modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    @PutMapping("/{equipement-id}")
    public EquipementDTO update(@PathVariable("equipement-id") Long id,
                                @Valid @RequestBody EquipementRequest request) {
        return equipementDtoMapper.toDto(equipementService.update(id, EquipementMapper.toEntity(request)));
    }

    @Operation(summary = "Supprimer un équipement")
    @ApiResponse(responseCode = "204", description = "Équipement supprimé")
    @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    @DeleteMapping("/{equipement-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("equipement-id") Long id) {
        equipementService.deleteById(id);
    }
}
