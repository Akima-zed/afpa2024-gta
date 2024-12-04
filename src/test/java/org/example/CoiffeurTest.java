package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoiffeurTest {
    @Test
    @DisplayName("choisirTypeCoupe")
    void testChoisirTypeDeCoupe(){
        Personnage personnage = new Personnage("John", 10, 175, "Homme");
        org.example.Coiffeur coiffeur = new org.example.Coiffeur("Coiffeur", 0, 180, "M");

        coiffeur.choisirTypeDeCoupe(personnage);

        assertEquals(3, personnage.getLongueurCheveux());

        coiffeur.choisirTypeDeCoupe(personnage);

        assertEquals(0, personnage.getLongueurCheveux());
    }
    @Test
    void effectuerLeTravail() {
    }

    @Test
    void faireUneCoupe() {
    }

    @Test
    void facturerClient() {
    }
}
