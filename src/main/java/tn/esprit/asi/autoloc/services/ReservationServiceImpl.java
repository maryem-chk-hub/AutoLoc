package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.entities.StatutReservation;
import tn.esprit.asi.autoloc.repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService{

    private final ReservationRepository rrep ;
    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return rrep.save(reservation);
    }

    @Override
    public void supprimerReservation(long idReservation) {
        rrep.deleteById(idReservation);

    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return rrep.save(reservation);
    }

    @Override
    public List<Reservation> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Reservation reservationParId(long idReservation) {
        return rrep.findById(idReservation).get();
    }

    @Override
    public List<Reservation> ajouterListe(List<Reservation> reservation) {
        return rrep.saveAll(reservation);
    }

    @Override
    public Reservation selectRByDB(LocalDate date) {
        return rrep.findByDateDebutGreaterThan(date);
    }

    @Override
    public List<Reservation> selectByFinEtStatus(LocalDate debut, LocalDate fin, StatutReservation s) {
        return rrep.findAllByDateFinBetweenAndStatut(debut , fin , s  );
    }
    @Scheduled(fixedDelay = 5000)
    public void fixedDelay(){
        System.out.println("method with fixed delay ");
    }
}
