package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonnageTest {

    @Test
    @DisplayName("payer valide")
    void testPayer() {
        Personnage crediteur = new Personnage("Julie", 30, 160, "Femme");
        Personnage cible = new Personnage("zed", 25, 170, "Homme");
        boolean resultat = crediteur.payer(crediteur, cible, 50);
        assertTrue(resultat);
        assertEquals(150, crediteur.getArgent());
        assertEquals(250, cible.getArgent());

    }

    @Test
    @DisplayName("payer invalide")
    void testPayerEchec() {
        Personnage crediteur = new Personnage("Julie", 30, 160, "Femme");
        Personnage cible = new Personnage("zed", 25, 170, "Homme");
        boolean resultat = crediteur.payer(crediteur, cible, 300);
        assertFalse(resultat);
        assertEquals(200, crediteur.getArgent());
        assertEquals(200, cible.getArgent());
    }


    @Test
    @DisplayName("crediter valide")
    void testCrediter() {
        Personnage personnage = new Personnage("Julie", 30, 160, "Femme");
        personnage.crediter(100);
        assertEquals(300, personnage.getArgent());
    }

    @Test
    @DisplayName("attaquer personnage")
    void testAttaquerPersonne() {
        Personnage attaquant = new Personnage("Julie", 30, 160, "Femme");
        Personnage cible = new Personnage("zed", 25, 170, "Homme");
        attaquant.attaquerPersonne(20, cible);
        assertEquals(130, cible.getPointsVie());
    }


}