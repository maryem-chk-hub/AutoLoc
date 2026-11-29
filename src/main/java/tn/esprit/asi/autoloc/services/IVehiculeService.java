package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule Vehicule);
    void supprimerVehicule(long idVehicule);
    Vehicule modifierVehicule(Vehicule Vehicule);
    List<Vehicule> afficherListe();
    Vehicule VehiculeParId(long idVehicule);
    List<Vehicule> ajouterListe( List<Vehicule> Vehicule);
}
