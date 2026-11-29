package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement Equipement);
    void supprimerEquipement(long idEquipement);
    Equipement modifierEquipement(Equipement Equipement);
    List<Equipement> afficherListe();
    Equipement EquipementParId(long idEquipement);
    List<Equipement> ajouterListe( List<Equipement> Equipement);
}
