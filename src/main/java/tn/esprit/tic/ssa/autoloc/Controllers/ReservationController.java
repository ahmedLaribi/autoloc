package tn.esprit.tic.ssa.autoloc.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.entities.Reservation;
import tn.esprit.tic.ssa.autoloc.service.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("reservation")
public class ReservationController {
    private final IReservationService reservationService;
    @PostMapping("ajout" )
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }
    @PutMapping
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @GetMapping
    public List<Reservation> getall() {
        return reservationService.consulterReservations();
    }

    @GetMapping("/getById/{idReservation}")
    public Reservation getReservationById(@PathVariable Long idReservation) {
        return reservationService.consulterReservationById(idReservation);
    }
    @DeleteMapping("/delete/{idReservation}")
    public void deleteById(@PathVariable Long idReservation) {
        reservationService.supprimerReservationById(idReservation);
    }

    @GetMapping("/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }


    @GetMapping("/count-by-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

}
