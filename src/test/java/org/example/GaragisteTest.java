package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


class GaragisteTest {

    private Garagiste garagiste;
    private Voiture voiture;
    private Personnage joueur;
    private MarqueVehicules marque;
    private ModeleVehicules modele;
    private int prix;

    @BeforeEach
    void setUp() {  // Initialisation d'un garagiste, d'un propriétaire et d'une voiture pour les tests
        joueur = new Personnage("Julie", 10, 160, "Femme");
        garagiste = new Garagiste("MécanoMax", 15, 175, "Homme");
        voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "gris", joueur);
        MarqueVehicules marque = MarqueVehicules.AUDI;
        ModeleVehicules modele = ModeleVehicules.SLPKNT;
        prix = 50;
    }

    @Test
    void testListerCompetence() {// On ne peut pas tester directement la méthode car elle attend une entrée utilisateur.
        garagiste.listerCompetence(); // tester l'affichage
        Assertions.assertDoesNotThrow(() -> garagiste.listerCompetence());//vérif si méthode ne revoit pas exception
    }

    @Test
    void testReparerLeMoteur() {
        //cas valide
        voiture.moteur.setPointDegats(50);
        joueur.setArgent(100);
        garagiste.reparerLeMoteur(joueur, voiture);
        assertEquals(100, voiture.moteur.getPointDegats(), "Les dégâts du moteur devraient être " +
                "réparés à 100%.");
        assertEquals(50, joueur.getArgent(), "Le solde du joueur devrait être réduit de 50€.");
        //cas solde insuffisant
        voiture.moteur.setPointDegats(70);
        joueur.setArgent(20);
        garagiste.reparerLeMoteur(joueur, voiture);
        assertEquals(100, voiture.getPointsDegats()," Les dégats ne doivent pas être réparée, le " +
                "solde du joueur est insuffisant .");
        assertEquals(20, joueur.getArgent(), "Le solde du joueur ne doit pas changer si la " +
                "réparation échoue.");
    }

    @Test
    public void testReparerCarrosserie() {
        // cas valide
        voiture.setPointsDegats(50);  // Simuler des dégâts à 50%
        joueur.setArgent(100);  // Solde suffisant pour la réparation
        garagiste.reparerCarrosserie(joueur, voiture);
        assertEquals(100, voiture.getPointsDegats(), "Les dégâts de la carrosserie devraient être " +
                "réparés à 100%.");
        assertEquals(50, joueur.getArgent(), "Le solde du joueur devrait être réduit de 50€.");
        //cas invalide solde insuffisant
        voiture.setPointsDegats(50);  // Simuler des dégâts à 50%
        joueur.setArgent(10);  // Solde insuffisant pour la réparation
        garagiste.reparerCarrosserie(joueur, voiture);
        assertEquals(50, voiture.getPointsDegats(), "Les dégâts de la carrosserie ne doivent pas " +
                "être réparés si les fonds sont insuffisants.");
        assertEquals(10, joueur.getArgent(), "Le solde du joueur ne doit pas changer si la " +
                "réparation échoue.");
    }

    @Test
    void testEffectuerLeTravail() { // simule le choix utilisateur pour vérifier si ça correspond
        voiture.setPointsDegats(50);  // Dégâts à 50% sur la carrosserie
        garagiste.effectuerLeTravail(0, joueur, voiture);  // Réparer la carrosserie (idCompetence = 0)
        assertEquals(100, voiture.getPointsDegats(), "La carrosserie devrait être réparée à 100%.");

        voiture.moteur.setPointDegats(50);  // Dégâts moteur à 50%
        garagiste.effectuerLeTravail(1, joueur, voiture);  // Réparer le moteur (idCompetence = 1)
        assertEquals(100, voiture.moteur.getPointDegats(), "Le moteur devrait être réparé à 100%.");
    }

    @Test
    void testRepeindreLeVehicule() {
        //cas valide
        String input = "Rouge\n"; // Simule l'entrée utilisateur "Rouge"
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        joueur.setArgent(100);
        garagiste.repeindreLeVehicule(joueur, voiture);
        assertEquals("Rouge", voiture.getCouleur(), "La couleur du véhicule devrait être Rouge.");
        assertEquals(50, joueur.getArgent(), "Le solde du joueur devrait être réduit de 50€.");
    }
    @Test
    void testRepeindreLeVehiculeAvecArgentInsuffisant() {
        joueur.setArgent(40);  // Le joueur a 40€, pas assez pour la peinture qui coûte 50€
        String input = "Rouge\n";  // Simule l'entrée de la couleur "Rouge"
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        assertEquals("gris",voiture.getCouleur(),"La couleur initiale du véhicule devrait être gris.");
        garagiste.repeindreLeVehicule(joueur, voiture); // Le garagiste tente de refaire la peinture
        // Vérifier que la couleur du véhicule n'a pas changé et que l'argent du joueur n'a pas été modifié
        assertEquals("gris", voiture.getCouleur(), "La couleur du véhicule ne doit pas changer si " +
                "l'argent est insuffisant.");
        assertEquals(40, joueur.getArgent(), "Le solde du joueur ne doit pas changer si l'argent " +
                "est insuffisant pour la peinture.");
    }

    @Test
    void testFacturerClient() {// Initialiser les données de test
        voiture.setPointsDegats(50);
        garagiste.reparerCarrosserie(joueur, voiture);   // Simulation de réparation de la carrosserie
        assertEquals(50, garagiste.getTotalFacture(), "Le total de la facture doit correspondre à " +
                "la réparation de la carrosserie.");// Vérifier que la facture correspond à la réparation
        garagiste.facturerClient();
        // Vérifier que la voiture en cours est réinitialisée après la facturation
        assertNull(garagiste.getVoitureEnCours(), "La voiture en cours doit être réinitialisée après" +
                " la facturation.");

    }

    @Test
    void testAcheterVehicule() {
        // cas valide
        garagiste.acheterVehicule(joueur, marque, modele, prix); // achat effectuer
        assertEquals(1, joueur.getVehicules().size(), "Le joueur doit avoir un véhicule.");
        assertEquals(100, joueur.getArgent(), "Le joueur doit avoir 100 € après l'achat.");
        // cas pas assez d'argent*
        assertEquals(0, joueur.getVehicules().size(), "Le joueur ne doit avoir aucun véhicule.");
        assertEquals(40, joueur.getArgent(), "Le joueur doit toujours avoir 40 €.");

    }

    @Test
    void testVendreVehicule() {
        garagiste.vendreVehicule(joueur);
        assertEquals(250,joueur.getArgent(),"Le joueur devrait etre créditer");
        assertEquals(1,joueur.getVehicules().size(),"le joueur possède 1 véhicule");
    }




}
