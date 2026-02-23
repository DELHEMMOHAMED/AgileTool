package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MeetingReport {

    private String auteur;
    private String participants; // Simple : "Alice,Bob,Charlie"
    private LocalDate date;
    private List<ActionItem> actions;

    public MeetingReport(String auteur, String participants, LocalDate date) {
        this.auteur = auteur;
        this.participants = participants;
        this.date = date;
        this.actions = new ArrayList<>();
    }

    public void ajouterAction(ActionItem action) {
        actions.add(action);
    }

    public String getAuteur() {
        return auteur;
    }

    public String getParticipants() {
        return participants;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<ActionItem> getActions() {
        return actions;
    }
}

