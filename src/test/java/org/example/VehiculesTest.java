package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class VehiculesTest {

    private Personnage proprietaire;
    private Vehicules voiture;

    @Test
    @DisplayName("conduire")
    void testConduire() {
        //cas normal
        Personnage joueur = new Personnage("zed", 20, 175, "Homme");
        Personnage joueur2 = new Personnage("julie", 11, 160, "Femme");
        voiture = new Voiture(MarqueVehicules.AUDI, ModeleVehicules.MTLCA, "Rouge", proprietaire);

        // Cas normal : personne ne conduit encore
        voiture.conduire(joueur);
        assertTrue(voiture.getConducteur().contains(joueur), "Le joueur doit être le conducteur.");
        assertTrue(joueur.isEnConduite(), "Le joueur doit être en conduite.");

        // Simulation d'entrée utilisateur pour voler le véhicule
        String simulationInput = "O\n"; // Simule la réponse "O" pour voler le véhicule
        InputStream inputStream = new ByteArrayInputStream(simulationInput.getBytes());
        System.setIn(inputStream);

        // Cas où un conducteur est déjà présent
        voiture.conduire(joueur2);
        assertTrue(voiture.getConducteur().contains(joueur2), "Le nouveau joueur doit être le conducteur après vol.");
        assertFalse(voiture.getConducteur().contains(joueur), "L'ancien conducteur doit être remplacé.");
        assertTrue(joueur2.isEnConduite(), "Le nouveau joueur doit être en conduite.");
        assertFalse(joueur.isEnConduite(), "L'ancien conducteur ne doit plus être en conduite.");

        // Réinitialisation de l'entrée standard
        System.setIn(System.in);
    }

    @Test
    @DisplayName("prendre dégats")
    void prendreDegats() {
        Personnage joueur = new Personnage("zed", 20, 175, "Homme");
        voiture = new Voiture(MarqueVehicules.AUDI, ModeleVehicules.MTLCA, "Rouge", proprietaire);
        // Cas 1 : dégâts rendant le véhicule inutilisable
        voiture.prendreDegats(100);

        assertEquals(0,voiture.getPointsDegats(),"Les points de dégâts du véhicule doivent être à 0.");
        assertEquals(0,voiture.moteur.getPointDegats(),"Les points de dégâts du moteur doivent " +
                "être à 0.");
        assertTrue(voiture.getConducteur().isEmpty(), "Le conducteur doit être expulsé.");
        assertFalse(joueur.isEnConduite(), "Le conducteur ne doit plus être en conduite.");

        // Réinitialisation pour le cas 2
        voiture.setPointsDegats(100);
        voiture.moteur.setPointDegats(100);
        voiture.conduire(joueur);

        // Cas 2 : dégâts partiels
        voiture.prendreDegats(50);

        assertEquals(50, voiture.getPointsDegats(), "Les points de dégâts du véhicule doivent être " +
                "à 50.");
        assertEquals(50, voiture.moteur.getPointDegats(), "Les points de dégâts du moteur doivent " +
                "être à 50.");
        assertFalse(voiture.getConducteur().isEmpty(), "Le conducteur doit encore être présent.");
        assertTrue(joueur.isEnConduite(), "Le conducteur doit toujours être en conduite.");

    }

    @Test
    @DisplayName("Dégat négatif")
    void testDegatsNegatifs() {
        // Initialisation de la voiture avec des valeurs valides
        Personnage proprietaire = new Personnage("Proprio", 30, 180, "Femme");
        Personnage joueur = new Personnage("zed", 20, 175, "Homme");
        voiture = new Voiture(MarqueVehicules.AUDI, ModeleVehicules.MTLCA, "Rouge", proprietaire);

        // Simulation d'un conducteur
        voiture.getConducteur().add(joueur);

        // Appliquer des dégâts négatifs
        voiture.prendreDegats(-20);

        // Vérifications
        assertEquals(100, voiture.getPointsDegats(), "Les points de dégâts du véhicule ne doivent pas changer.");
        assertEquals(100, voiture.moteur.getPointDegats(), "Les points de dégâts du moteur ne doivent pas changer.");
        assertTrue(voiture.getConducteur().contains(joueur), "Les conducteurs ne doivent pas être affectés.");
    }

    @Test
    @DisplayName("sortir véhicule")
    void sortirVehicule() {
        Personnage joueur2 = new Personnage("julie", 11, 160, "Femme");
        voiture = new Voiture(MarqueVehicules.AUDI, ModeleVehicules.MTLCA, "Rouge", proprietaire);
        voiture.conduire(joueur2);

        voiture.sortirVehicule(joueur2);

        assertFalse(voiture.getConducteur().contains(joueur2));
        assertFalse(joueur2.isEnConduite());

        // cas echec pour sortir du vehicule
        voiture.sortirVehicule(joueur2);
        assertFalse(voiture.getConducteur().contains(joueur2));
    }
}