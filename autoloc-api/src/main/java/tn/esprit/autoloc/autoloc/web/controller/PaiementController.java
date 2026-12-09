package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IPaiementService;
import tn.esprit.autoloc.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.autoloc.web.dto.PaiementDtoMapper;

import java.util.List;

@Tag(name = "Paiements", description = "Consultation des paiements (lecture seule)")
@RestController
@AllArgsConstructor
@RequestMapping("/paiements")
public class PaiementController {

    private final IPaiementService paiementService;
    private final PaiementDtoMapper paiementDtoMapper;

    @Operation(summary = "Lister les paiements")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<PaiementDTO> findAll() {
        return paiementDtoMapper.toDtoList(paiementService.findAll());
    }

    @Operation(summary = "Consulter un paiement par son identifiant")
    @ApiResponse(responseCode = "200", description = "Paiement trouvé")
    @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    @GetMapping("/{paiement-id}")
    public PaiementDTO findById(
            @Parameter(description = "Identifiant du paiement")
            @PathVariable("paiement-id") Long id) {
        return paiementDtoMapper.toDto(paiementService.findById(id));
    }
}
