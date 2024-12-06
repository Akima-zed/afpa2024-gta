package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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
    private Voiture voiture2;
    private Personnage joueur;
    private Personnage joueur2;
    private MarqueVehicules marque;
    private ModeleVehicules modele;
    private int prix;

    @BeforeEach
    void setUp() {  // Initialisation d'un garagiste, d'un propriétaire et d'une voiture pour tout les tests
        joueur = new Personnage("Julie", 10, 160, "Femme");
        joueur2 = new Personnage("zed",11,155,"Homme");
        garagiste = new Garagiste("Mécanonix", 15, 175, "Homme");
        voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "gris", joueur);
        voiture2 = new Voiture(MarqueVehicules.FERRARI, ModeleVehicules.MTLCA, "rouge", joueur);
        MarqueVehicules marque = MarqueVehicules.AUDI;
        ModeleVehicules modele = ModeleVehicules.SLPKNT;
        prix = 50;
    }

    @Test
    @DisplayName("lister compétence")
    void testListerCompetence() {
        garagiste.listerCompetence(); // tester l'affichage
        Assertions.assertDoesNotThrow(() -> garagiste.listerCompetence());//vérif si méthode ne revoit pas exception
    }

    @Test
    @DisplayName("Réparer Moteur ")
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
    @DisplayName("Réparer carrosserie ")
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
    @DisplayName("Effectuer le travail ")
    void testEffectuerLeTravail() { // simule le choix utilisateur pour vérifier si ça correspond
        voiture.setPointsDegats(50);  // Dégâts à 50% sur la carrosserie
        garagiste.effectuerLeTravail(0, joueur, voiture);  // Réparer la carrosserie (idCompetence = 0)
        assertEquals(100, voiture.getPointsDegats(), "La carrosserie devrait être réparée à 100%.");

        voiture.moteur.setPointDegats(50);  // Dégâts moteur à 50%
        garagiste.effectuerLeTravail(1, joueur, voiture);  // Réparer le moteur (idCompetence = 1)
        assertEquals(100, voiture.moteur.getPointDegats(), "Le moteur devrait être réparé à 100%.");
    }

    @Test
    @DisplayName("Repeindre le véhicule cas normal ")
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
    @DisplayName("Repeindre le véhicule solde insuffisant ")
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
    @DisplayName("essai entré choix de couleur ")
    void testRepeindreLeVehiculeAvecTroisEssais() {
        // Cas où l'utilisateur entre trois fois une valeur invalide
        String input = "123\ngris\n!!\n"; // Simule 3 entrées invalides
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        joueur.setArgent(100); // Le joueur a de l'argent pour la peinture
        String couleurInitiale = voiture.getCouleur(); // Récupérer la couleur initiale (gris)

        garagiste.repeindreLeVehicule(joueur, voiture);

        // Vérification que la couleur du véhicule n'a pas changé après trois essais infructueux
        assertEquals(couleurInitiale, voiture.getCouleur(), "La couleur du véhicule ne doit pas changer" +
                " après trois essais infructueux.");
        assertEquals(50, joueur.getArgent(), "L'argent du joueur ne doit pas changer après trois " +
                "essais infructueux.");

    }

    @Test
    @DisplayName("Facturer client ")
    void testFacturerClient() {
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
    @DisplayName("achat véhicule ")
    void testAcheterVehicule() {

        voiture.setProprietaire(null); // Assurez-vous que le véhicule n'a pas de propriétaire
        joueur.setArgent(150); // Le joueur a assez d'argent pour acheter
        garagiste.getStockVehiculeOccasion().clear(); // Réinitialiser le stock
        garagiste.getStockVehiculeOccasion().add(voiture); // Ajouter la voiture au stock


        String input = "1\n";  // Simuler le choix 1 .
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Achat du véhicule avec un prix déterminé par les dégâts
        int prix = voiture.getPointsDegats() > 90 ? 100 : 50;
        garagiste.acheterVehicule(joueur); // Tentative d'achat

        // cas avec argent suffisant
        assertEquals(1, joueur.getVehicules().size(), "Le joueur doit posséder 1 véhicule.");
        assertEquals(150 - prix, joueur.getArgent(), "Le solde du joueur doit être réduit du prix " +
                "d'achat.");
        assertEquals(joueur, voiture.getProprietaire(), "Le joueur doit être le propriétaire du véhicule.");

        // cas pas assez d'argent
        joueur.setArgent(40);
        garagiste.getStockVehiculeOccasion().clear(); // Réinitialiser le stock
        garagiste.getStockVehiculeOccasion().add(voiture); // Ajouter à nouveau la voiture
        System.setIn(new ByteArrayInputStream(input.getBytes())); // Re-simuler l'entrée
        garagiste.acheterVehicule(joueur);
        assertEquals(1, joueur.getVehicules().size(), "Le joueur ne doit pas avoir de nouveau" +
                " véhicule.");
        assertEquals(40, joueur.getArgent(), "Le solde du joueur ne doit pas changer.");

        // Restaurer System.in après le test
        System.setIn(System.in);
    }

    @Test
    @DisplayName("vendre véhicule ")
    void testVendreVehicule() {
        // Configuration initiale
        joueur.setArgent(200); // Le joueur commence avec 200 €
        joueur.getVehicules().clear(); // Réinitialiser la liste des véhicules
        voiture.setProprietaire(joueur);
        joueur.getVehicules().add(voiture); // Ajouter un véhicule au joueur

        // Vérifications préliminaires
        assertEquals(1, joueur.getVehicules().size(), "Le joueur doit posséder 1 véhicule avant " +
                "la vente.");
        assertEquals(200, joueur.getArgent(), "Le solde initial du joueur doit être de 200 €.");

        // Simuler les entrées utilisateur pour vendre le véhicule
        String simulatedInput = "1\nO\n"; // Le joueur choisit le premier véhicule et confirme la vente
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes())); // Simuler System.in

        // Appeler la méthode vendreVehicule
        garagiste.vendreVehicule(joueur);

        // Vérifications après la vente
        assertEquals(0, joueur.getVehicules().size(), "Le joueur ne doit plus avoir de véhicules" +
                " après la vente.");
        assertEquals(300, joueur.getArgent(), "Le solde doit être augmenté de 100 € (prix pour un" +
                " véhicule avec dégâts > 90).");
        assertTrue(garagiste.getStockVehiculeOccasion().contains(voiture), "Le véhicule vendu doit être" +
                " ajouté au stock d'occasion.");

        // Tester la réponse "N" pour annuler la vente
        joueur.getVehicules().add(voiture); // Ajouter à nouveau le véhicule
        simulatedInput = "1\nN\n"; // Le joueur choisit le premier véhicule mais annule la vente
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes())); // Simuler System.in

        garagiste.vendreVehicule(joueur);

        // Vérifications après l'annulation
        assertEquals(1, joueur.getVehicules().size(), "Le joueur doit toujours posséder son " +
                "véhicule après annulation.");
        assertEquals(300, joueur.getArgent(), "Le solde du joueur ne doit pas changer après " +
                "annulation.");

        // Tester un choix invalide
        simulatedInput = "2\n"; // Le joueur choisit une option invalide
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes())); // Simuler System.in

        garagiste.vendreVehicule(joueur);

        // Vérifications après un choix invalide
        assertEquals(1, joueur.getVehicules().size(), "Le joueur doit toujours posséder son" +
                " véhicule après un choix invalide.");
        assertEquals(300, joueur.getArgent(), "Le solde du joueur ne doit pas changer après" +
                " un choix invalide.");

        // Restaurer System.in
        System.setIn(System.in);
    }

    @Test
    @DisplayName("ajout occasion au garage ")
    public void testAjouterVehiculeAuGarageOccasion() {
        // vérif si véhicule bien ajouter au stock
        garagiste.ajouterVehiculeAuGarageOccasion(voiture);
        assertTrue(garagiste.getStockVehiculeOccasion().contains(voiture));

    }

    @Test
    @DisplayName("achat occasion cas normal")
    public void testAcheterVehiculeOccasion() {
        // Le joueur a assez d'argent
        joueur.setArgent(150);  // Le joueur a assez d'argent pour acheter la voiture

        // Ajouter la voiture au stock du garagiste
        garagiste.getStockVehiculeOccasion().clear();  // Réinitialiser le stock
        garagiste.getStockVehiculeOccasion().add(voiture);  // Ajouter la voiture au stock

        int argentInitial = joueur.getArgent();  // Sauvegarder l'argent initial du joueur

        // Simuler l'entrée de l'utilisateur pour choisir le véhicule (choisir la première voiture)
        System.setIn(new ByteArrayInputStream("1\n".getBytes()));  // Le joueur choisit le véhicule 1
        garagiste.acheterVehiculeOccasion(joueur);  // Le joueur tente d'acheter la voiture

        // Assertions pour vérifier l'achat du véhicule
        assertTrue(joueur.getVehicules().contains(voiture), "La voiture n'a pas été ajoutée.");
        assertEquals(argentInitial - 100, joueur.getArgent(), "Le solde du joueur n'a pas été mis " +
                "à jour correctement.");
        assertEquals(joueur, voiture.getProprietaire(), "Le joueur n'est pas le propriétaire de la voiture.");
   }

    @Test
    @DisplayName("achat occasion cas solde insuffisant")
    public void testAcheterVehiculeOccasion_insuffisant() {

        joueur.setArgent(50);  // Le joueur a 50€, mais le prix de la voiture est de 100€

        // Ajouter la voiture au stock du garagiste
        garagiste.getStockVehiculeOccasion().clear();  // Réinitialiser le stock
        garagiste.getStockVehiculeOccasion().add(voiture);  // Ajouter la voiture au stock

        int argentInitial = joueur.getArgent();  // Sauvegarder l'argent initial du joueur

        // Vérification avant de commencer l'achat
        System.out.println("Argent initial: " + argentInitial);
        System.out.println("Avant achat, véhicules du joueur: " + joueur.getVehicules().size());

        // Simuler l'entrée de l'utilisateur pour choisir le véhicule (choisir la première voiture)
        System.setIn(new ByteArrayInputStream("1\n".getBytes()));  // Le joueur choisit la voiture 1
        garagiste.acheterVehiculeOccasion(joueur);  // Le joueur tente d'acheter la voiture

        // Vérifications après l'achat
        System.out.println("Après achat, véhicules du joueur: " + joueur.getVehicules().size());

        // Assertions pour vérifier que l'achat n'a pas eu lieu
        assertFalse(joueur.getVehicules().contains(voiture), "La voiture n'a pas été ajoutée.");
        assertEquals(argentInitial, joueur.getArgent(), "Le solde du joueur doit rester inchangé.");
        assertTrue(garagiste.getStockVehiculeOccasion().contains(voiture), "Le véhicule doit rester dans le " +
                "stock du garagiste.");

    }
}





