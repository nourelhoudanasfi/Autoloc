package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IClientService;
import tn.esprit.autoloc.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.autoloc.web.dto.ClientDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.ClientMapper;
import tn.esprit.autoloc.autoloc.web.dto.ClientRequest;

import java.util.List;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@AllArgsConstructor
@RequestMapping("/clients")
public class ClientController {

    private final IClientService clientService;
    private final ClientDtoMapper clientDtoMapper;

    @Operation(summary = "Lister les clients")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<ClientDTO> findAll() {
        return clientDtoMapper.toDtoList(clientService.findAll());
    }

    @Operation(summary = "Consulter un client par son identifiant")
    @ApiResponse(responseCode = "200", description = "Client trouvé")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @GetMapping("/{client-id}")
    public ClientDTO findById(
            @Parameter(description = "Identifiant du client")
            @PathVariable("client-id") Long id) {
        return clientDtoMapper.toDto(clientService.findById(id));
    }

    @Operation(summary = "Ajouter un client")
    @ApiResponse(responseCode = "201", description = "Client créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(@Valid @RequestBody ClientRequest request) {
        return clientDtoMapper.toDto(clientService.create(ClientMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier un client")
    @ApiResponse(responseCode = "200", description = "Client modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @PutMapping("/{client-id}")
    public ClientDTO update(@PathVariable("client-id") Long id, @Valid @RequestBody ClientRequest request) {
        return clientDtoMapper.toDto(clientService.update(id, ClientMapper.toEntity(request)));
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
