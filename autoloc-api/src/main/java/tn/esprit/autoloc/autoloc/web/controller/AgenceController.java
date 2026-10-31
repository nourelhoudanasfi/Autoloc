package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.service.IAgenceService;
import tn.esprit.autoloc.autoloc.service.ISimulationService;
import tn.esprit.autoloc.autoloc.calcul.VehiculeOffre;
import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RestController
@AllArgsConstructor
@RequestMapping("/agences")
public class AgenceController {

    IAgenceService agenceService;
    ISimulationService simulationService;

    @Operation(summary = "Simuler le total des tarifs des véhicules d'une agence")
    @GetMapping(value = "/{agence-id}/simulation", produces = "text/plain;charset=UTF-8")
    public String simuler(@PathVariable("agence-id") Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulationService.simuler(agenceService.findById(id), jours, offre);
    }
}