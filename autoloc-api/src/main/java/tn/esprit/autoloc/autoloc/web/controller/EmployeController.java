package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IEmployeService;
import tn.esprit.autoloc.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.autoloc.web.dto.EmployeDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.EmployeMapper;
import tn.esprit.autoloc.autoloc.web.dto.EmployeRequest;

import java.util.List;

@Tag(name = "Employés", description = "Gestion des employés")
@RestController
@AllArgsConstructor
@RequestMapping("/employes")
public class EmployeController {

    private final IEmployeService employeService;
    private final EmployeDtoMapper employeDtoMapper;

    @Operation(summary = "Lister les employés")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<EmployeDTO> findAll() {
        return employeDtoMapper.toDtoList(employeService.findAll());
    }

    @Operation(summary = "Consulter un employé par son identifiant")
    @ApiResponse(responseCode = "200", description = "Employé trouvé")
    @ApiResponse(responseCode = "404", description = "Employé introuvable")
    @GetMapping("/{employe-id}")
    public EmployeDTO findById(
            @Parameter(description = "Identifiant de l'employé")
            @PathVariable("employe-id") Long id) {
        return employeDtoMapper.toDto(employeService.findById(id));
    }

    @Operation(summary = "Ajouter un employé")
    @ApiResponse(responseCode = "201", description = "Employé créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDTO create(@Valid @RequestBody EmployeRequest request) {
        return employeDtoMapper.toDto(employeService.create(EmployeMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier un employé")
    @ApiResponse(responseCode = "200", description = "Employé modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Employé introuvable")
    @PutMapping("/{employe-id}")
    public EmployeDTO update(@PathVariable("employe-id") Long id, @Valid @RequestBody EmployeRequest request) {
        return employeDtoMapper.toDto(employeService.update(id, EmployeMapper.toEntity(request)));
    }

    @Operation(summary = "Supprimer un employé")
    @ApiResponse(responseCode = "204", description = "Employé supprimé")
    @ApiResponse(responseCode = "404", description = "Employé introuvable")
    @DeleteMapping("/{employe-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("employe-id") Long id) {
        employeService.deleteById(id);
    }
}
