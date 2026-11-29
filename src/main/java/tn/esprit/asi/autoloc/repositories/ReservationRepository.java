package tn.esprit.asi.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.entities.StatutReservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Reservation findByDateDebutGreaterThan(LocalDate date);

    List<Reservation> findAllByDateFinBetweenAndStatut(
            LocalDate d1,
            LocalDate d2,
            StatutReservation s
    );

    Reservation findByDateDebut(LocalDate d);
}