package models;

import enums.RequirementStatus;

import java.time.LocalDate;

public class Requirement {

    private static int compteur = 1; // Génération automatique des IDs

    private String id;
    private String titre;
    private String description;
    private RequirementStatus statut;

    // Champs utilisés selon l'état
    private LocalDate datePrevueAnalyse; // Pour A_ANALYSER

    private int charge;                  // Pour ANALYSE
    private LocalDate dateDebut;         // Pour ANALYSE
    private LocalDate dateFin;           // Pour ANALYSE

    private String raisonAnnulation;     // Pour ANNULE

    private int tauxProgression;         // 0 à 100
    private boolean termine;

    public Requirement(String titre, String description) {
        this.id = "REQ-" + compteur++; // ID auto
        this.titre = titre;
        this.description = description;
        this.statut = RequirementStatus.A_ANALYSER; // État par défaut
        this.tauxProgression = 0;
        this.termine = false;
    }

    // --- Getters & Setters ---

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public RequirementStatus getStatut() {
        return statut;
    }

    public void setStatut(RequirementStatus statut) {
        this.statut = statut;
    }

    public LocalDate getDatePrevueAnalyse() {
        return datePrevueAnalyse;
    }

    public void setDatePrevueAnalyse(LocalDate datePrevueAnalyse) {
        this.datePrevueAnalyse = datePrevueAnalyse;
    }

    public int getCharge() {
        return charge;
    }

    public void setCharge(int charge) {
        this.charge = charge;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getRaisonAnnulation() {
        return raisonAnnulation;
    }

    public void setRaisonAnnulation(String raisonAnnulation) {
        this.raisonAnnulation = raisonAnnulation;
    }

    public int getTauxProgression() {
        return tauxProgression;
    }

    public void setTauxProgression(int tauxProgression) {
        this.tauxProgression = tauxProgression;
    }

    public boolean isTermine() {
        return termine;
    }

    public void setTermine(boolean termine) {
        this.termine = termine;
    }
}

