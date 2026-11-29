package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Paiement;
import tn.esprit.asi.autoloc.repositories.PaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService{

    private final PaiementRepository rrep ;
    @Override
    public Paiement ajouterPaiement(Paiement Paiement) {
        return rrep.save(Paiement);
    }

    @Override
    public void supprimerPaiement(long idPaiement) {
        rrep.deleteById(idPaiement);

    }

    @Override
    public Paiement modifierPaiement(Paiement Paiement) {
        return rrep.save(Paiement);
    }

    @Override
    public List<Paiement> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Paiement PaiementParId(long idPaiement) {
        return rrep.findById(idPaiement).get();
    }

    @Override
    public List<Paiement> ajouterListe(List<Paiement> Paiement) {
        return rrep.saveAll(Paiement);
    }
}
