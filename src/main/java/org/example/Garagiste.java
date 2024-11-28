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
    public void listerCompetence() {  //  j'affiche la liste des competence (tache) dispo du garagiste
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
            System.out.println( " Entrée non valide, veuillez choisir une tâche entre : 0 - 1 - 2 ! ");
        }
    }

    // je crée les méthodes relatives aux différentes tâches
    public void reparerLeMoteur() {
        System.out.println( getPseudo() + " répare le moteur du véhicule. ");
    }

    public void reparerCarrosserie() {
        System.out.println( getPseudo() + " répare la carrosserie du véhicule. ");
    }

    public void repeindreLeVehicule() {
        System.out.println( getPseudo() + " repeint le véhicule. ");
    }

    @Override
    public void facturerClient() {

    }
}
