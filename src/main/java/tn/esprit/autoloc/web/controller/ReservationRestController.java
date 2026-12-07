
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservation;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "ReservationRim", description = "Gestion : Reservation")
@RestController
@RequestMapping("/Reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservation iReservation;

    // 1. Ajouter une Reservation
    @Operation(summary = "Ajouter une Reservation")
    @PostMapping("/add")
    public Reservation createReservation(@RequestBody Reservation Reservation) {
        return iReservation.addReservation(Reservation);
    }

    // 2. Afficher une Reservation par ID
    @Operation(summary = "Afficher une Reservation par ID")
    @GetMapping("/{idReservation}")
    public Reservation afficherReservation(
            @PathVariable("idReservation") Long idReservation) {

        return iReservation.getById(idReservation);
    }

    // 3. Modifier une Reservation
    @Operation(summary = "Modifier une Reservation")
    @PutMapping("/update/{idReservation}")
    public Reservation modifierReservation(
            @PathVariable("idReservation") Long idReservation,
            @RequestBody Reservation Reservation) {

        return iReservation.updateReservation(idReservation, Reservation);
    }

    // 4. Supprimer une Reservation
    @Operation(summary = "Supprimer une Reservation")
    @DeleteMapping("/{idReservation}")
    public void supprimerReservation(
            @PathVariable("idReservation") Long idReservation) {

        iReservation.deleteReservation(idReservation);
    }

    // 5. Afficher toutes les Reservations
    @Operation(summary = "Afficher toutes les Reservations")
    @GetMapping("/getAll")
    public List<Reservation> afficherReservations() {
        return iReservation.findAll();
    }
    @GetMapping("/getPardate/{date}")
    List<Reservation> afficherParDate(@PathVariable LocalDate date){
        return iReservation.getResParDate(date);
    }
}
