package org.example;

public class Garagiste extends Personnage implements Metiers {
    private String[] competence; // je crée un tableau de compétence vide

    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

        competence = new String[]{    // j'initialise
                "Réparer la carrosserie ",
                "Réparer le moteur ",
                "Repeindre le véhicule "
        };
    }

    @Override
    public void listerCompetence() {
        System.out.println( " Compétence disponible pour " + getPseudo() + " : ");
        for (int tache  = 0 ; tache < competence.length; tache++) {
            System.out.println( tache + ":" + competence[tache]);
        }
    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
        if (idCompetence == 0) {
            reparerCarrosserie();
        } else if (idCompetence == 1) {
            reparerLeMoteur();
        } else if (idCompetence == 2) {
            repeindreLeVehicule();
        } else {
            System.out.println( " entrée non reconnue choix possible : 0 - 1 - 2 . ");
        }
    }

    @Override
    public void facturerClient() {

    }
}
