package repo;

import models.ActionItem;
import models.MeetingReport;

import java.io.*;
import java.time.LocalDate;

public class MeetingReportRepository {

    // Sauvegarde un rapport dans un fichier texte
    public void sauvegarder(MeetingReport report, String dossier) {

        String nomFichier = dossier + "/rapport_" + report.getDate() + ".txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(nomFichier))) {

            pw.println("Auteur : " + report.getAuteur());
            pw.println("Participants : " + report.getParticipants());
            pw.println("Date : " + report.getDate());
            pw.println();
            pw.println("Actions :");
            pw.println("---------------------------");

            for (ActionItem a : report.getActions()) {
                pw.println("Quoi : " + a.getQuoi());
                pw.println("Qui  : " + a.getQui());
                pw.println("Quand: " + a.getQuand());
                pw.println();
            }

        } catch (IOException e) {
            System.out.println("Erreur sauvegarde rapport : " + e.getMessage());
        }
    }
}
