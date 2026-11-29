package tn.esprit.asi.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.asi.autoloc.entities.Paiement;
import tn.esprit.asi.autoloc.entities.Reservation;

@Repository
public interface PaiementRepository extends JpaRepository <Paiement,Long>{



}
