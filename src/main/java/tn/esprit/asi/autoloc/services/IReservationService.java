package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.entities.StatutReservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    void supprimerReservation(long idReservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> afficherListe();
    Reservation reservationParId(long idReservation);
    List<Reservation> ajouterListe( List<Reservation> reservation);
    Reservation selectRByDB(LocalDate date);
    List<Reservation> selectByFinEtStatus(LocalDate debut, LocalDate fin , StatutReservation s);
}
