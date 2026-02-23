package models;

import enums.ConstraintStatus;

import java.time.LocalDate;

public class Constraint {

    private static int compteur = 1;

    private String id;
    private String description;
    private ConstraintStatus statut;

    private String verifiePar;          // Pour VERIFIEE
    private LocalDate dateVerification; // Pour VERIFIEE

    private String raisonAnnulation;    // Pour ANNULEE

    public Constraint(String description) {
        this.id = "CON-" + compteur++;
        this.description = description;
        this.statut = ConstraintStatus.A_PRENDRE_EN_COMPTE;
    }

    // --- Getters & Setters ---

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ConstraintStatus getStatut() {
        return statut;
    }

    public void setStatut(ConstraintStatus statut) {
        this.statut = statut;
    }

    public String getVerifiePar() {
        return verifiePar;
    }

    public void setVerifiePar(String verifiePar) {
        this.verifiePar = verifiePar;
    }

    public LocalDate getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(LocalDate dateVerification) {
        this.dateVerification = dateVerification;
    }

    public String getRaisonAnnulation() {
        return raisonAnnulation;
    }

    public void setRaisonAnnulation(String raisonAnnulation) {
        this.raisonAnnulation = raisonAnnulation;
    }
}

