package services;

import models.Constraint;

import java.util.ArrayList;
import java.util.List;

public class ConstraintService {

    private List<Constraint> constraints;

    public ConstraintService() {
        this.constraints = new ArrayList<>();
    }

    // Ajouter une contrainte
    public void ajouterConstraint(Constraint constraint) {
        constraints.add(constraint);
    }

    // Lister toutes les contraintes
    public List<Constraint> listerConstraints() {
        return constraints;
    }

    // Chercher par ID
    public Constraint trouverParId(String id) {
        for (Constraint c : constraints) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    // Mettre à jour une contrainte
    public boolean mettreAJourConstraint(Constraint constraint) {
        for (int i = 0; i < constraints.size(); i++) {
            if (constraints.get(i).getId().equals(constraint.getId())) {
                constraints.set(i, constraint);
                return true;
            }
        }
        return false;
    }
}
