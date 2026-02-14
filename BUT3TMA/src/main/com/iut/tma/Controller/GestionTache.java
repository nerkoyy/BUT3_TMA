package main.com.iut.tma.Controller;

import java.util.List;

import main.com.iut.tma.Modele.Tache;

public class GestionTache {

    public static void ajouterTache(List<Tache> taches, String nom, String description) {
        if(nom == null || description == null) {
            ItemTacheNullException.error("Le nom et la description de la tâche ne peuvent pas être nuls.");
            return;
        }
        Tache nouvelleTache = new Tache(nom, description, false);
        taches.add(nouvelleTache);
    }

    public static void doneTache(List<Tache> taches, List<Tache> tachesDone, String nom, String description) {
        for (Tache tache : taches) {
            if (tache.getNom().equals(nom) && tache.getDescription().equals(description)) {
                taches.remove(tache);
                tachesDone.add(new Tache(nom, description, true));
                break;
            }
        }
    }
}
