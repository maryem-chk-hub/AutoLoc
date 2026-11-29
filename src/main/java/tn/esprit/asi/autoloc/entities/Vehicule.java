package tn.esprit.asi.autoloc.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule ;
    String immatriculation ;
    String marque;
    String modele;
    BigDecimal tarifJournalier ;
    @Enumerated(EnumType.STRING)
    CategorieVehicule  categorie  ;
    @Enumerated(EnumType.STRING)
    StatutVehicule statut ;
    @OneToMany(mappedBy = "v")
     @JsonIgnore
    List<Reservation> R;
    @ManyToMany
    List<Equipement> E;
    @OneToMany(mappedBy = "v")
     @JsonIgnore
    List<Maintenance> M;
    @ManyToOne
    Agence a;

    public Long getIdVehicule() {
        return idVehicule;
    }
    public void setIdVehicule(Long idVehicule) {
        this.idVehicule = idVehicule;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public BigDecimal getTarifJournalier() {
        return tarifJournalier;
    }

    public void setTarifJournalier(BigDecimal tarifJournalier) {
        this.tarifJournalier = tarifJournalier;
    }

    public CategorieVehicule getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieVehicule categorie) {
        this.categorie = categorie;
    }

    public StatutVehicule getStatut() {
        return statut;
    }

    public void setStatut(StatutVehicule statut) {
        this.statut = statut;
    }

    public List<Reservation> getR() {
        return R;
    }

    public void setR(List<Reservation> r) {
        R = r;
    }

    public List<Equipement> getE() {
        return E;
    }

    public void setE(List<Equipement> e) {
        E = e;
    }

    public List<Maintenance> getM() {
        return M;
    }

    public void setM(List<Maintenance> m) {
        M = m;
    }

    public Agence getA() {
        return a;
    }

    public void setA(Agence a) {
        this.a = a;
    }

    public Vehicule(Long idVehicule, String immatriculation, String marque, String modele, BigDecimal tarifJournalier, CategorieVehicule categorie, StatutVehicule statut, List<Reservation> r, List<Equipement> e, List<Maintenance> m, Agence a) {
        this.idVehicule = idVehicule;
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        this.categorie = categorie;
        this.statut = statut;
        R = r;
        E = e;
        M = m;
        this.a = a;
    }

    public Vehicule() {
    }
}
