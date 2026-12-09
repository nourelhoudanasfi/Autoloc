package tn.esprit.autoloc.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.service.IReservationService;
import tn.esprit.autoloc.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.autoloc.web.dto.ReservationDtoMapper;
import tn.esprit.autoloc.autoloc.web.dto.ReservationMapper;
import tn.esprit.autoloc.autoloc.web.dto.ReservationRequest;

import java.util.List;

@Tag(name = "Réservations", description = "Gestion des réservations")
@RestController
@AllArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationDtoMapper reservationDtoMapper;

    @Operation(summary = "Lister les réservations")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<ReservationDTO> findAll() {
        return reservationDtoMapper.toDtoList(reservationService.findAll());
    }

    @Operation(summary = "Consulter une réservation par son identifiant")
    @ApiResponse(responseCode = "200", description = "Réservation trouvée")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @GetMapping("/{reservation-id}")
    public ReservationDTO findById(
            @Parameter(description = "Identifiant de la réservation")
            @PathVariable("reservation-id") Long id) {
        return reservationDtoMapper.toDto(reservationService.findById(id));
    }

    @Operation(summary = "Ajouter une réservation")
    @ApiResponse(responseCode = "201", description = "Réservation créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO create(@Valid @RequestBody ReservationRequest request) {
        return reservationDtoMapper.toDto(reservationService.create(ReservationMapper.toEntity(request)));
    }

    @Operation(summary = "Modifier une réservation")
    @ApiResponse(responseCode = "200", description = "Réservation modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @PutMapping("/{reservation-id}")
    public ReservationDTO update(@PathVariable("reservation-id") Long id,
                                 @Valid @RequestBody ReservationRequest request) {
        return reservationDtoMapper.toDto(reservationService.update(id, ReservationMapper.toEntity(request)));
    }

    @Operation(summary = "Supprimer une réservation")
    @ApiResponse(responseCode = "204", description = "Réservation supprimée")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @DeleteMapping("/{reservation-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("reservation-id") Long id) {
        reservationService.deleteById(id);
    }
}
