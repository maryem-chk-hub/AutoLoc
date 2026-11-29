package tn.esprit.asi.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.entities.StatutReservation;
import tn.esprit.asi.autoloc.services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping( "/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservationService ires;

    @PostMapping("/addres")
    Reservation ajouterRes(@RequestBody Reservation reservation) {
        return ires.ajouterReservation(reservation);
    }
    @DeleteMapping("/Delete/{idReservation}")
    void supprimerReservation(@PathVariable long idReservation){
        ires.supprimerReservation(idReservation);

    }
    @PutMapping("/modifier")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return ires.modifierReservation(reservation);
    }

    @GetMapping("/afficher")
    public List<Reservation> afficherListe() {
        return ires.afficherListe();
    }

    @GetMapping("/afficher/{idReservation}")
    public Reservation reservationParId(@PathVariable long idReservation) {
        return ires.reservationParId(idReservation);
    }

    @PostMapping("/ajouterListe")
    public List<Reservation> ajouterListe(
            @RequestBody List<Reservation> reservations) {
        return ires.ajouterListe(reservations);
    }
    @GetMapping("/searchByDate/{date}")
    public Reservation selectRByDB(@PathVariable LocalDate date) {
        return ires.selectRByDB(date);
    }
    @GetMapping("/selsetByFinEtStatut/{debut}/{fin}/{s}")
    public List<Reservation> selectByFinEtStatus(@PathVariable LocalDate debut, @PathVariable LocalDate fin, @PathVariable StatutReservation s) {
     return ires.selectByFinEtStatus(debut, fin , s );}
}
