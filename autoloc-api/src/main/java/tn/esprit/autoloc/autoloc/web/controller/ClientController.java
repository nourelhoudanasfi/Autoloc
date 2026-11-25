package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.domain.Client;
import tn.esprit.autoloc.autoloc.service.IClientService;
import tn.esprit.autoloc.autoloc.web.dto.ClientMapper;
import tn.esprit.autoloc.autoloc.web.dto.ClientRequest;

import java.util.List;
@SuppressWarnings("java:S4684")
@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@AllArgsConstructor
@RequestMapping("/clients")
public class ClientController {

    IClientService clientService;

    @Operation(summary = "Lister les clients")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    @Operation(summary = "Consulter un client par son identifiant")
    @ApiResponse(responseCode = "200", description = "Client trouvé")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @GetMapping("/{client-id}")
    public Client findById(
            @Parameter(description = "Identifiant du client")
            @PathVariable("client-id") Long id) {
        return clientService.findById(id);
    }

    @Operation(summary = "Ajouter un client")
    @ApiResponse(responseCode = "201", description = "Client créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client create(@RequestBody ClientRequest request) {
        return clientService.create(ClientMapper.toEntity(request));
    }

    @Operation(summary = "Modifier un client")
    @ApiResponse(responseCode = "200", description = "Client modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @PutMapping("/{client-id}")
    public Client update(@PathVariable("client-id") Long id, @RequestBody ClientRequest request) {
        return clientService.update(id, ClientMapper.toEntity(request));
    }

    @Operation(summary = "Supprimer un client")
    @ApiResponse(responseCode = "204", description = "Client supprimé")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @DeleteMapping("/{client-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("client-id") Long id) {
        clientService.deleteById(id);
    }
}