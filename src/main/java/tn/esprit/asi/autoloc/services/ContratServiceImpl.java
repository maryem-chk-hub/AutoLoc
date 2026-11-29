package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Contrat;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.repositories.ContratRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService{

    private final ContratRepository vehi ;
    @Override
    public Contrat ajouterContrat(Contrat Contrat) {
        return vehi.save(Contrat);
    }

    @Override
    public void supprimerContrat(long idContrat) {
        vehi.deleteById(idContrat);

    }

    @Override
    public Contrat modifierContrat(Contrat Contrat) {
        return vehi.save(Contrat);
    }

    @Override
    public List<Contrat> afficherListe() {
        return vehi.findAll();
    }

    @Override
    public Contrat ContratParId(long idContrat) {
        return vehi.findById(idContrat).get();
    }

    @Override
    public List<Contrat> ajouterListe(List<Contrat> Contrat) {
        return vehi.saveAll(Contrat);
    
    }
}
