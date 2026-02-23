import models.*;
import enums.*;
import services.*;
import repo.*;

import java.time.LocalDate;
import java.util.Scanner;

public class AgileToolApp {

    private RequirementService requirementService = new RequirementService();
    private ConstraintService constraintService = new ConstraintService();
    private MeetingReportService reportService = new MeetingReportService();

    private RequirementRepository requirementRepo = new RequirementRepository();
    private ConstraintRepository constraintRepo = new ConstraintRepository();
    private MeetingReportRepository reportRepo = new MeetingReportRepository();

    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new AgileToolApp().menuPrincipal();
    }

    // ============================
    // MENU PRINCIPAL
    // ============================
    public void menuPrincipal() {
        int choix;

        do {
            System.out.println("\n===== AGILE TOOL =====");
            System.out.println("1. Gérer les besoins (Requirements)");
            System.out.println("2. Gérer les contraintes");
            System.out.println("3. Gérer les rapports de réunion");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = lireInt();

            switch (choix) {
                case 1: menuRequirements(); break;
                case 2: menuConstraints(); break;
                case 3: menuReports(); break;
                case 0: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    // ============================
    // MENU REQUIREMENTS
    // ============================
    private void menuRequirements() {
        int choix;

        do {
            System.out.println("\n--- GESTION DES REQUIREMENTS ---");
            System.out.println("1. Lister");
            System.out.println("2. Ajouter");
            System.out.println("3. Modifier");
            System.out.println("4. Sauvegarder CSV");
            System.out.println("5. Charger CSV");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = lireInt();

            switch (choix) {
                case 1: listerRequirements(); break;
                case 2: ajouterRequirement(); break;
                case 3: modifierRequirement(); break;
                case 4: requirementRepo.sauvegarder("requirements.csv", requirementService.listerRequirements()); break;
                case 5: requirementService.listerRequirements().clear();
                    requirementService.listerRequirements().addAll(requirementRepo.charger("requirements.csv"));
                    break;
                case 0: break;
                default: System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    private void listerRequirements() {
        System.out.println("\n===== LISTE DES REQUIREMENTS =====");

        for (Requirement r : requirementService.listerRequirements()) {

            System.out.println("--------------------------------------------");
            System.out.println("ID : " + r.getId());
            System.out.println("Titre : " + r.getTitre());
            System.out.println("Description : " + r.getDescription());
            System.out.println("Statut : " + r.getStatut());

            switch (r.getStatut()) {
                case A_ANALYSER:
                    System.out.println("Date prévue analyse : " + r.getDatePrevueAnalyse());
                    break;

                case ANALYSE:
                    System.out.println("Charge : " + r.getCharge());
                    System.out.println("Date début : " + r.getDateDebut());
                    System.out.println("Date fin : " + r.getDateFin());
                    break;

                case ANNULE:
                    System.out.println("Raison annulation : " + r.getRaisonAnnulation());
                    break;
            }

            System.out.println("Taux progression : " + r.getTauxProgression() + "%");
            System.out.println("Terminé : " + r.isTermine());
        }

        System.out.println("--------------------------------------------");
    }


    private void ajouterRequirement() {
        System.out.print("Titre : ");
        String titre = scanner.nextLine();

        System.out.print("Description : ");
        String desc = scanner.nextLine();

        Requirement r = new Requirement(titre, desc);

        // Choix du statut
        System.out.println("Statut (A_ANALYSER / ANALYSE / ANNULE) : ");
        RequirementStatus statut = RequirementStatus.valueOf(scanner.nextLine());
        r.setStatut(statut);

        // Champs selon statut
        if (statut == RequirementStatus.A_ANALYSER) {
            System.out.print("Date prévue d'analyse (AAAA-MM-JJ) : ");
            r.setDatePrevueAnalyse(LocalDate.parse(scanner.nextLine()));
        }

        if (statut == RequirementStatus.ANALYSE) {
            System.out.print("Charge (en jours) : ");
            r.setCharge(Integer.parseInt(scanner.nextLine()));

            System.out.print("Date début (AAAA-MM-JJ) : ");
            r.setDateDebut(LocalDate.parse(scanner.nextLine()));

            System.out.print("Date fin (AAAA-MM-JJ) : ");
            r.setDateFin(LocalDate.parse(scanner.nextLine()));
        }

        if (statut == RequirementStatus.ANNULE) {
            System.out.print("Raison de l'annulation : ");
            r.setRaisonAnnulation(scanner.nextLine());
        }

        // Champs communs
        System.out.print("Taux de progression (0-100) : ");
        r.setTauxProgression(Integer.parseInt(scanner.nextLine()));

        System.out.print("Terminé ? (true/false) : ");
        r.setTermine(Boolean.parseBoolean(scanner.nextLine()));

        requirementService.ajouterRequirement(r);

        System.out.println("Requirement ajouté avec ID : " + r.getId());
    }


    private void modifierRequirement() {
        System.out.print("ID du requirement : ");
        String id = scanner.nextLine();

        Requirement r = requirementService.trouverParId(id);

        if (r == null) {
            System.out.println("Aucun requirement trouvé.");
            return;
        }

        System.out.println("Titre actuel : " + r.getTitre());
        System.out.print("Nouveau titre (laisser vide pour garder) : ");
        String titre = scanner.nextLine();
        if (!titre.isEmpty()) r.setTitre(titre);

        System.out.println("Description actuelle : " + r.getDescription());
        System.out.print("Nouvelle description (laisser vide pour garder) : ");
        String desc = scanner.nextLine();
        if (!desc.isEmpty()) r.setDescription(desc);

        System.out.println("Statut actuel : " + r.getStatut());
        System.out.print("Nouveau statut (A_ANALYSER / ANALYSE / ANNULE) : ");
        String statutStr = scanner.nextLine();
        if (!statutStr.isEmpty()) {
            RequirementStatus statut = RequirementStatus.valueOf(statutStr);
            r.setStatut(statut);

            // On remet à zéro les champs spécifiques
            r.setDatePrevueAnalyse(null);
            r.setCharge(0);
            r.setDateDebut(null);
            r.setDateFin(null);
            r.setRaisonAnnulation(null);

            if (statut == RequirementStatus.A_ANALYSER) {
                System.out.print("Date prévue d'analyse (AAAA-MM-JJ) : ");
                String d = scanner.nextLine();
                if (!d.isEmpty()) r.setDatePrevueAnalyse(LocalDate.parse(d));
            } else if (statut == RequirementStatus.ANALYSE) {
                System.out.print("Charge (en jours) : ");
                String c = scanner.nextLine();
                if (!c.isEmpty()) r.setCharge(Integer.parseInt(c));

                System.out.print("Date début (AAAA-MM-JJ) : ");
                String dd = scanner.nextLine();
                if (!dd.isEmpty()) r.setDateDebut(LocalDate.parse(dd));

                System.out.print("Date fin (AAAA-MM-JJ) : ");
                String df = scanner.nextLine();
                if (!df.isEmpty()) r.setDateFin(LocalDate.parse(df));
            } else if (statut == RequirementStatus.ANNULE) {
                System.out.print("Raison de l'annulation : ");
                String raison = scanner.nextLine();
                if (!raison.isEmpty()) r.setRaisonAnnulation(raison);
            }
        }

        System.out.println("Taux de progression actuel : " + r.getTauxProgression());
        System.out.print("Nouveau taux (0-100, laisser vide pour garder) : ");
        String tauxStr = scanner.nextLine();
        if (!tauxStr.isEmpty()) {
            int taux = Integer.parseInt(tauxStr);
            if (taux < 0) taux = 0;
            if (taux > 100) taux = 100;
            r.setTauxProgression(taux);
        }

        System.out.println("Terminé ? actuel : " + r.isTermine());
        System.out.print("Terminé ? (true/false, laisser vide pour garder) : ");
        String termStr = scanner.nextLine();
        if (!termStr.isEmpty()) {
            r.setTermine(Boolean.parseBoolean(termStr));
        }

        System.out.println("Requirement mis à jour.");
    }


    // ============================
    // MENU CONSTRAINTS
    // ============================
    private void menuConstraints() {
        int choix;

        do {
            System.out.println("\n--- GESTION DES CONTRAINTES ---");
            System.out.println("1. Lister");
            System.out.println("2. Ajouter");
            System.out.println("3. Modifier");
            System.out.println("4. Sauvegarder CSV");
            System.out.println("5. Charger CSV");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = lireInt();

            switch (choix) {
                case 1: listerConstraints(); break;
                case 2: ajouterConstraint(); break;
                case 3: modifierConstraint(); break;
                case 4: constraintRepo.sauvegarder("constraints.csv", constraintService.listerConstraints()); break;
                case 5: constraintService.listerConstraints().clear();
                    constraintService.listerConstraints().addAll(constraintRepo.charger("constraints.csv"));
                    break;
                case 0: break;
                default: System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    private void listerConstraints() {
        System.out.println("\n===== LISTE DES CONTRAINTES =====");

        for (Constraint c : constraintService.listerConstraints()) {

            System.out.println("--------------------------------------------");
            System.out.println("ID : " + c.getId());
            System.out.println("Description : " + c.getDescription());
            System.out.println("Statut : " + c.getStatut());

            switch (c.getStatut()) {
                case VERIFIEE:
                    System.out.println("Vérifiée par : " + c.getVerifiePar());
                    System.out.println("Date vérification : " + c.getDateVerification());
                    break;

                case ANNULEE:
                    System.out.println("Raison annulation : " + c.getRaisonAnnulation());
                    break;

                default:
                    // Rien de spécial à afficher
                    break;
            }
        }

        System.out.println("--------------------------------------------");
    }


    private void ajouterConstraint() {
        System.out.print("Description : ");
        String desc = scanner.nextLine();

        Constraint c = new Constraint(desc);

        System.out.println("Statut (A_PRENDRE_EN_COMPTE / A_VERIFIER / VERIFIEE / ANNULEE) : ");
        ConstraintStatus statut = ConstraintStatus.valueOf(scanner.nextLine());
        c.setStatut(statut);

        if (statut == ConstraintStatus.VERIFIEE) {
            System.out.print("Vérifiée par : ");
            c.setVerifiePar(scanner.nextLine());

            System.out.print("Date de vérification (AAAA-MM-JJ) : ");
            c.setDateVerification(LocalDate.parse(scanner.nextLine()));
        }

        if (statut == ConstraintStatus.ANNULEE) {
            System.out.print("Raison de l'annulation : ");
            c.setRaisonAnnulation(scanner.nextLine());
        }

        constraintService.ajouterConstraint(c);

        System.out.println("Contrainte ajoutée avec ID : " + c.getId());
    }


    private void modifierConstraint() {
        System.out.print("ID de la contrainte : ");
        String id = scanner.nextLine();

        Constraint c = constraintService.trouverParId(id);

        if (c == null) {
            System.out.println("Aucune contrainte trouvée.");
            return;
        }

        System.out.println("Description actuelle : " + c.getDescription());
        System.out.print("Nouvelle description (laisser vide pour garder) : ");
        String desc = scanner.nextLine();
        if (!desc.isEmpty()) c.setDescription(desc);

        System.out.println("Statut actuel : " + c.getStatut());
        System.out.print("Nouveau statut (A_PRENDRE_EN_COMPTE / A_VERIFIER / VERIFIEE / ANNULEE) : ");
        String statutStr = scanner.nextLine();
        if (!statutStr.isEmpty()) {
            ConstraintStatus statut = ConstraintStatus.valueOf(statutStr);
            c.setStatut(statut);

            // On remet à zéro les champs spécifiques
            c.setVerifiePar(null);
            c.setDateVerification(null);
            c.setRaisonAnnulation(null);

            if (statut == ConstraintStatus.VERIFIEE) {
                System.out.print("Vérifiée par : ");
                String par = scanner.nextLine();
                if (!par.isEmpty()) c.setVerifiePar(par);

                System.out.print("Date de vérification (AAAA-MM-JJ) : ");
                String d = scanner.nextLine();
                if (!d.isEmpty()) c.setDateVerification(LocalDate.parse(d));
            } else if (statut == ConstraintStatus.ANNULEE) {
                System.out.print("Raison de l'annulation : ");
                String raison = scanner.nextLine();
                if (!raison.isEmpty()) c.setRaisonAnnulation(raison);
            }
        }

        System.out.println("Contrainte mise à jour.");
    }


    // ============================
    // MENU MEETING REPORTS
    // ============================
    private void menuReports() {
        int choix;

        do {
            System.out.println("\n--- RAPPORTS DE RÉUNION ---");
            System.out.println("1. Lister");
            System.out.println("2. Ajouter");
            System.out.println("3. Sauvegarder un rapport");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = lireInt();

            switch (choix) {
                case 1: listerReports(); break;
                case 2: ajouterReport(); break;
                case 3: sauvegarderReport(); break;
                case 0: break;
                default: System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    private void listerReports() {
        System.out.println("\n===== LISTE DES RAPPORTS =====");

        for (MeetingReport r : reportService.listerReports()) {

            System.out.println("--------------------------------------------");
            System.out.println("Auteur : " + r.getAuteur());
            System.out.println("Participants : " + r.getParticipants());
            System.out.println("Date : " + r.getDate());

            System.out.println("Actions :");
            for (ActionItem a : r.getActions()) {
                System.out.println("  - Quoi : " + a.getQuoi());
                System.out.println("    Qui : " + a.getQui());
                System.out.println("    Quand : " + a.getQuand());
            }
        }

        System.out.println("--------------------------------------------");
    }


    private void ajouterReport() {
        System.out.print("Auteur : ");
        String auteur = scanner.nextLine();

        System.out.print("Participants (séparés par des virgules) : ");
        String participants = scanner.nextLine();

        MeetingReport report = new MeetingReport(auteur, participants, LocalDate.now());

        System.out.println("Ajouter une action ? (o/n)");
        while (scanner.nextLine().equalsIgnoreCase("o")) {
            System.out.print("Quoi : ");
            String quoi = scanner.nextLine();

            System.out.print("Qui : ");
            String qui = scanner.nextLine();

            System.out.print("Quand (AAAA-MM-JJ) : ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            report.ajouterAction(new ActionItem(quoi, qui, date));

            System.out.println("Ajouter une autre action ? (o/n)");
        }

        reportService.ajouterReport(report);
        System.out.println("Rapport ajouté !");
    }

    private void sauvegarderReport() {
        System.out.print("Date du rapport (AAAA-MM-JJ) : ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        for (MeetingReport r : reportService.listerReports()) {
            if (r.getDate().equals(date)) {
                reportRepo.sauvegarder(r, "rapports");
                System.out.println("Rapport sauvegardé !");
                return;
            }
        }

        System.out.println("Aucun rapport trouvé pour cette date.");
    }

    // ============================
    // UTILITAIRE
    // ============================
    private int lireInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }
}
