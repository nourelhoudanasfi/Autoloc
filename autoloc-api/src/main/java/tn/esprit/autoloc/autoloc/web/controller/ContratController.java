package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IContratService;
import tn.esprit.autoloc.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.autoloc.web.dto.ContratDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.ContratMapper;
import tn.esprit.autoloc.autoloc.web.dto.ContratRequest;

import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats")
@RestController
@AllArgsConstructor
@RequestMapping("/contrats")
public class ContratController {

    private final IContratService contratService;
    private final ContratDtoMapper contratDtoMapper;

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<ContratDTO> findAll() {
        return contratDtoMapper.toDtoList(contratService.findAll());
    }

    @Operation(summary = "Consulter un contrat par son identifiant")
    @ApiResponse(responseCode = "200", description = "Contrat trouvé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @GetMapping("/{contrat-id}")
    public ContratDTO findById(
            @Parameter(description = "Identifiant du contrat")
            @PathVariable("contrat-id") Long id) {
        return contratDtoMapper.toDto(contratService.findById(id));
    }

    @Operation(summary = "Lister les contrats signés pendant l'année en cours (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée (éventuellement vide)")
    @GetMapping("/annee-en-cours")
    public List<ContratDTO> findSignesAnneeEnCours() {
        return contratDtoMapper.toDtoList(contratService.findSignesAnneeEnCours());
    }

    @Operation(summary = "Ajouter un contrat")
    @ApiResponse(responseCode = "201", description = "Contrat créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO create(@Valid @RequestBody ContratRequest request) {
        return contratDtoMapper.toDto(contratService.create(ContratMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @PutMapping("/{contrat-id}")
    public ContratDTO update(@PathVariable("contrat-id") Long id, @Valid @RequestBody ContratRequest request) {
        return contratDtoMapper.toDto(contratService.update(id, ContratMapper.toEntity(request)));
    }

    @Operation(summary = "Supprimer un contrat")
    @ApiResponse(responseCode = "204", description = "Contrat supprimé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @DeleteMapping("/{contrat-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("contrat-id") Long id) {
        contratService.deleteById(id);
    }
}
