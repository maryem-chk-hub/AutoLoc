package tn.esprit.asi.autoloc.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAgence  ;
    String nom ;
    String ville;
    String adresse;
    String telephone ;
    @OneToMany(mappedBy = "a")
    @JsonIgnore
    List<Vehicule> v;
    @OneToMany(mappedBy = "A")
    @JsonIgnore
    List<Employe> E ;
}