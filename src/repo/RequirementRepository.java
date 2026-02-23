package repo;

import models.Requirement;
import enums.RequirementStatus;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RequirementRepository {

    // Sauvegarde dans un fichier CSV
    public void sauvegarder(String chemin, List<Requirement> requirements) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(chemin))) {

            // En-tête CSV
            pw.println("id;titre;description;statut;datePrevueAnalyse;charge;dateDebut;dateFin;raisonAnnulation;tauxProgression;termine");

            for (Requirement r : requirements) {
                pw.println(
                        r.getId() + ";" +
                                r.getTitre() + ";" +
                                r.getDescription() + ";" +
                                r.getStatut() + ";" +
                                (r.getDatePrevueAnalyse() != null ? r.getDatePrevueAnalyse() : "") + ";" +
                                r.getCharge() + ";" +
                                (r.getDateDebut() != null ? r.getDateDebut() : "") + ";" +
                                (r.getDateFin() != null ? r.getDateFin() : "") + ";" +
                                (r.getRaisonAnnulation() != null ? r.getRaisonAnnulation() : "") + ";" +
                                r.getTauxProgression() + ";" +
                                r.isTermine()
                );
            }

        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde des requirements : " + e.getMessage());
        }
    }

    // Chargement depuis un fichier CSV
    public List<Requirement> charger(String chemin) {
        List<Requirement> liste = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(chemin))) {

            String ligne = br.readLine(); // Ignorer l'en-tête

            while ((ligne = br.readLine()) != null) {
                String[] t = ligne.split(";");

                // Création du requirement
                Requirement r = new Requirement(t[1], t[2]);

                // On force l'ID (car généré automatiquement sinon)
                // On utilise la réflexion simple : on modifie le champ via setter privé
                // → Pour un projet débutant, on accepte de modifier directement le champ
                try {
                    java.lang.reflect.Field f = Requirement.class.getDeclaredField("id");
                    f.setAccessible(true);
                    f.set(r, t[0]);
                } catch (Exception ignored) {}

                r.setStatut(RequirementStatus.valueOf(t[3]));

                if (!t[4].isEmpty()) r.setDatePrevueAnalyse(LocalDate.parse(t[4]));
                r.setCharge(Integer.parseInt(t[5]));
                if (!t[6].isEmpty()) r.setDateDebut(LocalDate.parse(t[6]));
                if (!t[7].isEmpty()) r.setDateFin(LocalDate.parse(t[7]));
                if (!t[8].isEmpty()) r.setRaisonAnnulation(t[8]);
                r.setTauxProgression(Integer.parseInt(t[9]));
                r.setTermine(Boolean.parseBoolean(t[10]));

                liste.add(r);
            }

        } catch (IOException e) {
            System.out.println("Erreur lors du chargement des requirements : " + e.getMessage());
        }

        return liste;
    }
}
