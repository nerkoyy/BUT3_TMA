package test.com.iut.tma.test.controller;

import java.util.List;

import main.com.iut.tma.Controller.GestionTache;
import main.com.iut.tma.Modele.Tache;

public class GestionTacheTest {
    private GestionTache gestionTache;

    @org.junit.Before
    public void setUp() throws Exception {
        gestionTache = new GestionTache();
    }

    @org.junit.Test
    public void testAjouterTache() {
        // Test de l'ajout d'une tâche
        List<Tache> taches = new java.util.ArrayList<>();
        boolean result = gestionTache.ajouterTache(taches ,"test", "test");
        org.junit.Assert.assertTrue(result);
    }

    @org.junit.Test
    public void testSupprimerTache() {
        // Test de la suppression d'une tâche
        String nomTache = "Test Tâche à supprimer";
        gestionTache.ajouterTache(nomTache, "Description");
        boolean result = gestionTache.supprimerTache(nomTache);
        org.junit.Assert.assertTrue(result);
    }
}
