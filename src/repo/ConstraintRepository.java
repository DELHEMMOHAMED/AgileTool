package repo;

import enums.ConstraintStatus;
import models.Constraint;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConstraintRepository {

    public void sauvegarder(String chemin, List<Constraint> constraints) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(chemin))) {

            pw.println("id;description;statut;verifiePar;dateVerification;raisonAnnulation");

            for (Constraint c : constraints) {
                pw.println(
                        c.getId() + ";" +
                                c.getDescription() + ";" +
                                c.getStatut() + ";" +
                                (c.getVerifiePar() != null ? c.getVerifiePar() : "") + ";" +
                                (c.getDateVerification() != null ? c.getDateVerification() : "") + ";" +
                                (c.getRaisonAnnulation() != null ? c.getRaisonAnnulation() : "")
                );
            }

        } catch (IOException e) {
            System.out.println("Erreur sauvegarde contraintes : " + e.getMessage());
        }
    }

    public List<Constraint> charger(String chemin) {
        List<Constraint> liste = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(chemin))) {

            String ligne = br.readLine(); // Ignorer l'en-tête

            while ((ligne = br.readLine()) != null) {
                String[] t = ligne.split(";");

                Constraint c = new Constraint(t[1]);

                // Forcer l'ID
                try {
                    java.lang.reflect.Field f = Constraint.class.getDeclaredField("id");
                    f.setAccessible(true);
                    f.set(c, t[0]);
                } catch (Exception ignored) {}

                c.setStatut(ConstraintStatus.valueOf(t[2]));

                if (!t[3].isEmpty()) c.setVerifiePar(t[3]);
                if (!t[4].isEmpty()) c.setDateVerification(LocalDate.parse(t[4]));
                if (!t[5].isEmpty()) c.setRaisonAnnulation(t[5]);

                liste.add(c);
            }

        } catch (IOException e) {
            System.out.println("Erreur chargement contraintes : " + e.getMessage());
        }

        return liste;
    }
}
