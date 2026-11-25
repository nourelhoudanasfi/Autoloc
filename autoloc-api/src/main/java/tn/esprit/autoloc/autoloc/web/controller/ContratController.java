package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.domain.Contrat;
import tn.esprit.autoloc.autoloc.service.IContratService;
import tn.esprit.autoloc.autoloc.web.dto.ContratMapper;
import tn.esprit.autoloc.autoloc.web.dto.ContratRequest;

import java.util.List;
@SuppressWarnings("java:S4684")
@Tag(name = "Contrats", description = "Gestion des contrats")
@RestController
@AllArgsConstructor
@RequestMapping("/contrats")
public class ContratController {

    IContratService contratService;

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @Operation(summary = "Consulter un contrat par son identifiant")
    @ApiResponse(responseCode = "200", description = "Contrat trouvé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @GetMapping("/{contrat-id}")
    public Contrat findById(
            @Parameter(description = "Identifiant du contrat")
            @PathVariable("contrat-id") Long id) {
        return contratService.findById(id);
    }

    @Operation(summary = "Ajouter un contrat")
    @ApiResponse(responseCode = "201", description = "Contrat créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contrat create(@RequestBody ContratRequest request) {
        return contratService.create(ContratMapper.toEntity(request));
    }

    @Operation(summary = "Modifier un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @PutMapping("/{contrat-id}")
    public Contrat update(@PathVariable("contrat-id") Long id, @RequestBody ContratRequest request) {
        return contratService.update(id, ContratMapper.toEntity(request));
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