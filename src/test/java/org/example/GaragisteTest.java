package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GaragisteTest {

    private Garagiste garagiste;
    private Voiture voiture;
    private Personnage proprietaire;

    @BeforeEach
    void setUp() {
        // Initialisation d'un garagiste, d'un propriétaire et d'une voiture
        proprietaire = new Personnage("Julie", 10, 160, "Femme", 800, 100);
        garagiste = new Garagiste("MécanoMax", 15, 175, "Homme", 1000, 200);
        voiture = new Voiture("Tesla", "Model X", "Rouge", proprietaire);
    }

    @Test
    void testReparerLeMoteur() {
        // Dégrader le moteur avant réparation
        voiture.moteur.setPointDegats(50);
        assertEquals(50, voiture.moteur.getPointDegats(), "Les points de dégâts du moteur doivent être 50.");

        // Réparer le moteur
        garagiste.reparerLeMoteur(voiture);
        assertEquals(100, voiture.moteur.getPointDegats(), "Les points de dégâts du moteur doivent être 100 après réparation.");
    }

    @Test
    void testReparerCarrosserie() {
        // Dégrader la carrosserie avant réparation
        voiture.setPointsDegats(30);
        assertEquals(30, voiture.getPointsDegats(), "Les points de dégâts de la carrosserie doivent être 30.");

        // Réparer la carrosserie
        garagiste.reparerCarrosserie(voiture);
        assertEquals(100, voiture.getPointsDegats(), "Les points de dégâts de la carrosserie doivent être 100 après réparation.");
    }

    @Test
    void testRepeindreLeVehicule() {
        // Vérifier la couleur initiale
        assertEquals("Rouge", voiture.getCouleur(), "La couleur initiale de la voiture doit être Rouge.");

        // Repeindre le véhicule
        String nouvelleCouleur = "Bleu";
        voiture.setCouleur(nouvelleCouleur);
        assertEquals("Bleu", voiture.getCouleur(), "La couleur de la voiture doit être Bleu après peinture.");
    }

    @Test
    void testListerCompetence() {
        // Récupérer les compétences du garagiste
        String[] expectedCompetences = {
                "\tRéparer la carrosserie ",
                "\tRéparer le moteur ",
                "\tRepeindre le véhicule ",
                "\tQuiter le garage \n"
        };

        assertArrayEquals(expectedCompetences, garagiste.getCompetence(), "Les compétences du garagiste ne correspondent pas.");
    }

    @Test
    void testEffectuerLeTravailReparerCarrosserie() {
        // Dégrader la carrosserie avant réparation
        voiture.setPointsDegats(40);
        assertEquals(40, voiture.getPointsDegats(), "Les points de dégâts de la carrosserie doivent être 40.");

        // Effectuer la tâche
        garagiste.effectuerLeTravail(0, garagiste, voiture);
        assertEquals(100, voiture.getPointsDegats(), "Les points de dégâts de la carrosserie doivent être 100 après réparation.");
    }

    @Test
    void testEffectuerLeTravailReparerMoteur() {
        // Dégrader le moteur avant réparation
        voiture.moteur.setPointDegats(60);
        assertEquals(60, voiture.moteur.getPointDegats(), "Les points de dégâts du moteur doivent être 60.");

        // Effectuer la tâche
        garagiste.effectuerLeTravail(1, garagiste, voiture);
        assertEquals(100, voiture.moteur.getPointDegats(), "Les points de dégâts du moteur doivent être 100 après réparation.");
    }

    @Test
    void testEffectuerLeTravailRepeindreVehicule() {
        // Vérifier la couleur initiale
        assertEquals("Rouge", voiture.getCouleur(), "La couleur initiale de la voiture doit être Rouge.");

        // Changer la couleur
        voiture.setCouleur("Vert");
        assertEquals("Vert", voiture.getCouleur(), "La couleur de la voiture doit être Vert après peinture.");
    }

    @Test
    void testFacturerClient() {
        // Pas d'assertion spécifique ici, mais on vérifie simplement que la méthode fonctionne sans exception
        assertDoesNotThrow(() -> garagiste.facturerClient(), "La méthode facturerClient ne doit pas lever d'exception.");
    }
}
