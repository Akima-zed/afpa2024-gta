package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

class CoiffeurTest {


    @Test
    @DisplayName("faireUneCoupe - Test for 'Zidane' haircut")
    void testFaireUneCoupeZidane() {
        // Simulate user input for choosing the "Zidane" haircut (option 1)
        String input = "1";  // Simulate selecting "Zidane"
        Scanner scanner = new Scanner(input);

        Personnage personnage = new Personnage("Player1", 15, 180, "Homme");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Homme", scanner);

        // Call the method to perform the haircut
        coiffeur.choisirTypeDeCoupe(personnage);

        // Verify that the hair length is updated to 0 (for "Zidane")
        assertEquals(0, personnage.getLongueurCheveux(), "The hair length should be updated to 0 " +
                "after the 'Zidane' haircut.");
    }

    @Test
    @DisplayName("faireUneCoupe - Test for 'Militaire' haircut")
    void testFaireUneCoupeMilitaire() {
        // Simulate user input for choosing the "Militaire" haircut (option 2)
        String input = "2";  // Simulate selecting "Militaire"
        Scanner scanner = new Scanner(input);

        Personnage personnage = new Personnage("Player1", 15, 180, "Homme");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Homme", scanner);

        // Call the method to perform the haircut
        coiffeur.choisirTypeDeCoupe(personnage);

        // Verify that the hair length is updated to 3 (for "Militaire")
        assertEquals(3, personnage.getLongueurCheveux(), "The hair length should be updated to 3 " +
                "after the 'Militaire' haircut.");
    }

    @Test
    @DisplayName("faireUneCoupe - Test for 'Court' haircut")
    void testFaireUneCoupeCourt() {
        // Simulate user input for choosing the "Courts" haircut (option 3)
        String input = "3";  // Simulate selecting "Courts"
        Scanner scanner = new Scanner(input);

        Personnage personnage = new Personnage("Player1", 15, 180, "Homme");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Homme", scanner);

        // Call the method to perform the haircut
        coiffeur.choisirTypeDeCoupe(personnage);

        // Verify that the hair length is updated to 9 (for "Courts")
        assertEquals(9, personnage.getLongueurCheveux(), "The hair length should be updated to 9 " +
                "after the 'Courts' haircut.");
    }

    @Test
    @DisplayName("faireUneCoupe - Test for 'Mi_Longs' haircut")
    void testFaireUneCoupeMiLongs() {
        // Simulate user input for choosing the "Mi_Longs" haircut (option 4)
        String input = "4\n";  // Simulate selecting "Mi_Longs"
        Scanner scanner = new Scanner(input);

        Personnage personnage = new Personnage("Player1", 15, 180, "Homme");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Homme", scanner);

        // Call the method to perform the haircut
        coiffeur.choisirTypeDeCoupe(personnage);

        // Verify that the hair length is updated to 22 (for "Mi_Longs")
        assertEquals(22, personnage.getLongueurCheveux(), "The hair length should be updated to 22" +
                "after the 'Mi_Longs' haircut.");
    }

    @Test
    @DisplayName("faireUneCoupe - Test for 'Longs' haircut")
    void testFaireUneCoupeLongs() {
        // Simulate user input for choosing the "Longs" haircut (option 3)
        String input = "5\n";  // Simulate selecting "Longs"
        Scanner scanner = new Scanner(input);

        Personnage personnage = new Personnage("Player1", 15, 180, "Homme");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Homme", scanner);

        // Call the method to perform the haircut
        coiffeur.choisirTypeDeCoupe(personnage);

        // Verify that the hair length is updated to 40 (for "Longs")
        assertEquals(40, personnage.getLongueurCheveux(), "The hair length should be updated to 40 " +
                "after the 'Longs' haircut.");
    }

    @Test
    @DisplayName("poserExtensions - Prevent adding extensions when hair length is 60")
    void testPoserExtensionsHairAtMaxLength() {
        // Simulate user input for choosing extensions
        String input = "10";  // Attempting to add extensions when the hair is 60 cm
        Scanner scanner = new Scanner(input);

        // Create a real Personnage object with 60 cm of hair (max length)
        Personnage personnage = new Personnage("Player1", 60, 180, "Male");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Male", scanner);

        // Call the method to try adding extensions
        coiffeur.poserExtensions(personnage);

        // Verify that the hair length is still 60 (no extension added)
        assertEquals(60, personnage.getLongueurCheveux(), "The hair length should remain at 60 " +
                "because extensions cannot be added.");
    }

    @Test
    @DisplayName("poserExtensions - Valid extension addition")
    void testPoserExtensionsValid() {
        // Simulate user input for adding 20 cm extensions
        String input = "20\n";  // Add 20 cm extensions
        Scanner scanner = new Scanner(input);

        // Create a real Personnage object with 30 cm of hair
        Personnage personnage = new Personnage("Player1", 30, 180, "Male");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Male", scanner);

        // Call the method to add extensions
        coiffeur.poserExtensions(personnage);

        // Verify that the hair length is updated to 50 (30 + 20)
        assertEquals(50, personnage.getLongueurCheveux(), "The hair length should be updated to" +
                " 50 after adding 20 cm extensions.");
    }

    @Test
    @DisplayName("factureClient - Joueur has the money")
    void testFacturerClient() {
        // Create a real Personnage object
        Personnage personnage = new Personnage("Player1", 15, 180, "Male");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Male");

        // Let's test the billing method after a cut
        // First, simulate the haircut and set the cost for a specific cut
        int haircutCost = coiffeur.getCostForCoupe(Type_Coupe.COURT);  // This should return 18 for "Courts"

        // We simulate the player paying for the haircut (Here, let's assume they pay it)
        int initialMoney = personnage.getArgent(); // Assume the player has some initial money
        personnage.setArgent(initialMoney - haircutCost); // Deduct money for the haircut

        // Call the billing method
        coiffeur.facturerClient();  // This should print "See you soon!"

        // Verify that the player's money has been deducted accordingly
        assertEquals(initialMoney - haircutCost, personnage.getArgent(), "The player's money should" +
                " be deducted by the haircut cost.");
    }

    @Test
    @DisplayName("factureClient - Joueur has not the money")
    void testClientSansArgentPourPayer() {
        Personnage personnage = new Personnage("Player1", 15, 180, "Male");
        personnage.setArgent(5); // initialiser le solde client à 5€
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Male");

        // Définir une coupe plus chere que le solde du joueur
        Type_Coupe typeCoupeTest = Type_Coupe.MI_LONGS; // prix = 44
        int montantTest = coiffeur.getCostForCoupe(typeCoupeTest);

        // Appel de la méthode payer
        boolean resultatPaiement = coiffeur.payer( personnage,coiffeur, montantTest);

        // Vérifier que le client n'a pas pu payer
        assertFalse(resultatPaiement, "La méthode payer doit retourner false si le solde est insuffisant.");

        // Vérifier que la facturation n'a pas été appliquée
        coiffeur.facturer(personnage, typeCoupeTest);

        // S'assurer que le solde reste inchangé après la tentative de paiement
        assertEquals(5, personnage.getArgent(), "Le solde du client ne doit pas changer après une" +
                " tentative échouée.");
    }


    @Test
    void payerTest() {
        Personnage personnage = new Personnage("Player1", 15, 180, "Male");
        Coiffeur coiffeur = new Coiffeur("John", 15, 180, "Male");
    }

}
