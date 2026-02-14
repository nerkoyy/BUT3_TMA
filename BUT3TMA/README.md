## Lancement de l'application

# INTELIJ IDEA

- Télécharger le projet (git clone ou téléchargement en .zip)
- Ajouter un nouveau projet depuis le dossier téléchargé
- Lancement du projet java depuis App.java (racine)

## VSCODE

- Télécharger le projet (git clone ou téléchargement en .zip)
- Ajouter les extensions : (file -> Preferences -> Extensions)
    - Extension Pack for Java
    - Debugger for Java
    - Code runner
    - Test runner for Java
- Ouvrir le projet java dans VSCODE 
- Lancer l'application grace à Code runner

## Exécution des tests

- Vérifier l'installation de l'extension ```test runner for java```
- Dans la barre latérale à gauche, ouvrir ```Testing```
- Initialiser les tests pour java
- Lancer les tests

## Structure du projet

Le projet est découpé en parties distinctes comme suit :

# src
# Fichier principal

Aussi appelé ```main``` le fichier App.java contient le coeur du projet c'est dans ce dernier que la boucle principale s'exécute

# Controller

```main.com.iut.tma.Controller```
Le package Controller contient l'intégralité des méthodes du projet utilisées pour faire fonctionner ce dernier dans le fichier principal, notamment : 
- GestionTache.java : Action envers les taches (ajout, complétion...)
- Exceptions : Gestion des erreurs
- ListingTache.java : Action pour lister les taches

# Modele

```main.com.iut.tma.Modele```
Le package Modele contient les définitions des futurs objets du projets
- TAche.java : Défini le comprotement des taches

# Tests

```test.com.iut.tma.test```
Le package test contient l'ensemble des tests JUNIT du projet

# lib

Le dossier lib contient les libraires utiles au bon fonctionnement du projet, pour la version actuelle : 
- hamcrest-core-1.3.jar
- junit-4.13.2.jar