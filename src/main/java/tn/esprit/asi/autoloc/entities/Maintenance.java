package tn.esprit.asi.autoloc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idMaintenace ;
    //@Column(nullable = false , unique = true)
    LocalDate dateDebut;
    LocalDate dateFin;
    String description ;
    @ManyToOne
    Vehicule v;
}
