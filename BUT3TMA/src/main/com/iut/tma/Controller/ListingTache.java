package main.com.iut.tma.Controller;

import main.com.iut.tma.Modele.*;
import java.util.*;

public class ListingTache {
    
    public static void afficherTaches(List<Tache> taches) {
        int i=1;

        for (Tache tache : taches) {
            if(taches.size() == 0) {
                System.out.println("Aucune tâche à afficher.");
                return;
            }
            System.out.println("--- Tâche n°" + i + " ---");
            System.out.println("Nom : " + tache.getNom());
            System.out.println("Description : " + tache.getDescription());
            System.out.println("Fait : " + (tache.isDone() ? "Oui" : "Non"));
            i++;
        }

        System.out.println("-------------------");
    }
}
