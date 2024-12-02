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
        proprietaire = new Personnage("Julie", 10, 160, "Femme");
        garagiste = new Garagiste("MécanoMax", 15, 175, "Homme");
        voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "gris", proprietaire);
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

        String[] expectedCompetences = {
                "\tRéparer la carrosserie ",
                "\tRéparer le moteur ",
                "\tRepeindre le véhicule ",
                "\tQuiter le garage \n"
        };

        // cas correct
        assertArrayEquals(expectedCompetences, garagiste.getCompetence(), "Liste compétence valide.");

        // Cas incorrect
        String[] incorrect = {"Tâche inconnue !"};
        assertNotEquals(incorrect, garagiste.getCompetence(), "La liste des compétences ne doit pas être " +
                "différente de celle du constructeur");

    }

    @Test
    void testEffectuerLeTravailReparerCarrosserie() {
        // le véhicule arrive avec dégat
        voiture.setPointsDegats(40);
        assertEquals(40, voiture.getPointsDegats(), "Points de dégâts de la carrosserie sont à 40.");

        // vérif Effectuer la tâche avec remise a 100 des dégat
        garagiste.effectuerLeTravail(0, garagiste, voiture);
        assertEquals(100, voiture.getPointsDegats(), "Points de dégâts de la carrosserie à 100 .");
    }

    @Test
    void testEffectuerLeTravailReparerMoteur() {  //idem
        voiture.moteur.setPointDegats(60);
        assertEquals(60, voiture.moteur.getPointDegats(),"Les points de dégâts du moteur sont à 60.");
        garagiste.effectuerLeTravail(1, garagiste, voiture);
        assertEquals(100, voiture.moteur.getPointDegats(),"Points de dégâts au max après réparation.");
    }

    @Test
    void testRepeindreLeVehicule_avecCouleurVide() {
        voiture.setCouleur("Bleu"); // Couleur initiale
        garagiste.repeindreLeVehicule(voiture, "Rouge"); // cas valide
        assertEquals("Bleu", voiture.getCouleur(), "La couleur de la voiture devrait changer si" +
                " une couleur valide est fournie.");
        garagiste.repeindreLeVehicule(voiture, ""); // cas avec une couleur vide
        assertEquals("Bleu", voiture.getCouleur(), "La couleur de la voiture ne devrait pas changer" +
                " si l'entrée est vide.");
        garagiste.repeindreLeVehicule(voiture, null); // cas avec une entrée nulle
        assertEquals("Bleu", voiture.getCouleur(), "La couleur de la voiture ne devrait pas changer" +
                " si l'entrée est nulle.");
        garagiste.repeindreLeVehicule(voiture, "12345"); //cas avec une entrée que de chiffres
        assertEquals("Bleu", voiture.getCouleur(), "La couleur de la voiture ne devrait pas changer" +
                " si l'entrée contient uniquement des chiffres.");
        garagiste.repeindreLeVehicule(voiture,"&é#{([|`_\\//^@)]=}+°;§è_çà?");// avec que caractère spé.
        assertEquals("Bleu",voiture.getCouleur()," La couleur de la voiture ne devrait pas changer " +
                "si l'entrée contient uniquement des caractères spéciaux.");

    }

    @Test
    void testFacturerClient() {
        // Pas d'assertion spécifique ici, mais on vérifie simplement que la méthode fonctionne sans exception
        assertDoesNotThrow(() -> garagiste.facturerClient(), "La méthode facturerClient ne doit pas lever d'exception.");
    }

}
