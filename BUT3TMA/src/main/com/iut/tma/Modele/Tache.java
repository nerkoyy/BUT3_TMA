package main.com.iut.tma.Modele;

public class Tache {

    private String nom;
    private String description;
    private boolean isDone;

    public Tache(String nom, String description, boolean isDone) {
        this.nom = nom;
        this.description = description;
        this.isDone = isDone;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean isDone) {
        this.isDone = isDone;
    }
}
