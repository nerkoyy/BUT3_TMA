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
        gestionTache.ajouterTache(taches ,"test", "test");
        org.junit.Assert.assertEquals(1, taches.size());
    }

    @org.junit.Test
    public void testAjouterTacheError() {
        // Test de l'ajout d'une t^ache avec des valeurs nulles
        List<Tache> taches = new java.util.ArrayList<>();
        gestionTache.ajouterTache(taches ,null, null);
        org.junit.Assert.assertEquals(0, taches.size());
    }
}
