package tn.esprit.asi.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.asi.autoloc.entities.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {
}
