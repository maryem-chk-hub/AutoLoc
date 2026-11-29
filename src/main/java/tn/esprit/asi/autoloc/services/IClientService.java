package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Client;

import java.util.List;

public interface IClientService {
    Client ajouterClient(Client Client);
    void supprimerClient(long idClient);
    Client modifierClient(Client Client);
    List<Client> afficherListe();
    Client ClientParId(long idClient);
    List<Client> ajouterListe( List<Client> Client);
}
