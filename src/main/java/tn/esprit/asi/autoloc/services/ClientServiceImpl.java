package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Client;
import tn.esprit.asi.autoloc.repositories.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService{

    private final ClientRepository rrep ;
    @Override
    public Client ajouterClient(Client Client) {
        return rrep.save(Client);
    }

    @Override
    public void supprimerClient(long idClient) {
        rrep.deleteById(idClient);

    }

    @Override
    public Client modifierClient(Client Client) {
        return rrep.save(Client);
    }

    @Override
    public List<Client> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Client ClientParId(long idClient) {
        return rrep.findById(idClient).get();
    }

    @Override
    public List<Client> ajouterListe(List<Client> Client) {
        return rrep.saveAll(Client);
    }
}
