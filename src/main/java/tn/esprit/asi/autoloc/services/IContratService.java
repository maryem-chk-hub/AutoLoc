package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Contrat;

import java.time.LocalDate;
import java.util.List;

public interface IContratService {
    Contrat ajouterContrat(Contrat Contrat);
    void supprimerContrat(long idContrat);
    Contrat modifierContrat(Contrat Contrat);
    List<Contrat> afficherListe();
    Contrat ContratParId(long idContrat);
    List<Contrat> ajouterListe( List<Contrat> Contrat);
    //Contrat ajoutContrat(Contrat c , LocalDate Ddebut);
}
