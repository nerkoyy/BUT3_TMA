import java.util.*;
import main.com.iut.tma.Modele.*;
import main.com.iut.tma.Controller.*;


public class App {

    public static void main(String[] args) {
        List<Tache> taches = new ArrayList<>();
        List<Tache> tachesDone = new ArrayList<>();

        boolean run = true;

        System.out.println("[LOG] Lancement de l'application...");
        System.out.println("Bienvenue dans votre gestionnaire de tâches !");

        GestionTache.ajouterTache(taches, "Faire les courses", "Acheter du lait, du pain et des œufs");

        while(run){
            System.out.println("Actions disponibles :  ");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Afficher les tâches à faire");
            System.out.println("3. Afficher les tâches faites");
            System.out.println("4. Marquer une tâche comme faite");
            System.out.println("5. Quitter");

            Scanner scanner = new Scanner(System.in);
            int choix = scanner.nextInt();

            try {

            switch (choix) {
                case 1:
                    System.out.println("Entrez le nom de la tâche :");
                    scanner.nextLine(); 
                    String nom = scanner.nextLine();
                    System.out.println("Entrez la description de la tâche :");
                    String description = scanner.nextLine();
                    GestionTache.ajouterTache(taches, nom, description);
                    scanner.close();
                    break;
                case 2:
                    ListingTache.afficherTaches(taches);
                    break;
                case 3:
                    ListingTache.afficherTaches(tachesDone);
                    break;
                case 4:
                    System.out.println("Entrez le nom de la tâche à marquer comme faite :");
                    scanner.nextLine(); 
                    String nomDone = scanner.nextLine();
                    System.out.println("Entrez la description de la tâche à marquer comme faite :");
                    String descriptionDone = scanner.nextLine();
                    GestionTache.doneTache(taches, tachesDone, nomDone, descriptionDone);
                    break;
                case 5:
                    run = false;
                    System.out.println("[LOG] Fermeture de l'application...");
            }

            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        } 
    }
}