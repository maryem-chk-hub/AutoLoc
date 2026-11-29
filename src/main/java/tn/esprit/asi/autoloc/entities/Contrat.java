package tn.esprit.asi.autoloc.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idContrat ;
    LocalDate dateSignature ;
    BigDecimal montantTotal ;
    boolean valide ;
    @OneToOne(mappedBy = "ct")
    Reservation r  ;
    @OneToMany(mappedBy = "c")
    List<Paiement> p ;

    public Long getIdContrat() {
        return idContrat;
    }

    public void setIdContrat(Long idContrat) {
        this.idContrat = idContrat;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public boolean isValide() {
        return valide;
    }

    public void setValide(boolean valide) {
        this.valide = valide;
    }

    public Reservation getR() {
        return r;
    }

    public void setR(Reservation r) {
        this.r = r;
    }

    public List<Paiement> getP() {
        return p;
    }

    public void setP(List<Paiement> p) {
        this.p = p;
    }

    public Contrat(Long idContrat, LocalDate dateSignature, BigDecimal montantTotal, boolean valide, Reservation r, List<Paiement> p) {
        this.idContrat = idContrat;
        this.dateSignature = dateSignature;
        this.montantTotal = montantTotal;
        this.valide = valide;
        this.r = r;
        this.p = p;
    }

    public Contrat() {
    }
}
