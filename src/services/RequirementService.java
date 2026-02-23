package services;

import models.Requirement;

import java.util.ArrayList;
import java.util.List;

public class RequirementService {

    private List<Requirement> requirements;

    public RequirementService() {
        this.requirements = new ArrayList<>();
    }

    // Ajouter un besoin
    public void ajouterRequirement(Requirement requirement) {
        requirements.add(requirement);
    }

    // Retourner la liste complète
    public List<Requirement> listerRequirements() {
        return requirements;
    }

    // Chercher un besoin par ID
    public Requirement trouverParId(String id) {
        for (Requirement r : requirements) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null; // Pas trouvé
    }

    // Mettre à jour un besoin (exemple simple)
    public boolean mettreAJourRequirement(Requirement requirement) {
        for (int i = 0; i < requirements.size(); i++) {
            if (requirements.get(i).getId().equals(requirement.getId())) {
                requirements.set(i, requirement);
                return true;
            }
        }
        return false;
    }
}
