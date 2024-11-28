package org.example;

import java.util.Scanner;

public class Garagiste extends Personnage implements Metiers {

    // Attribut
    private String[] competence; // je crée un tableau de compétence vide

    // Constructeur
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

        competence = new String[]{    // j'initialise
                "Réparer la carrosserie ",
                "Réparer le moteur ",
                "Repeindre le véhicule "
        };
    }

    // Méthode
    @Override
    public void listerCompetence() {  //  j'affiche la liste des competence (tache) dispo du garagiste
        System.out.println( " Compétence disponible pour " + getPseudo() + " : ");
        for (int tache  = 0 ; tache < competence.length; tache++);

    }

    public void afficher() {
        System.out.println( getPseudo() + " sera votre garagiste aujourd'hui . ");
        System.out.println( " Voici les choix de réparation possible : ");
        for ( int choix = 0; choix < competence.length; choix++) {
            System.out.println(choix + " : " + competence[choix]);  // Affiche chaque compétence avec son indice
        }
    }

    public void getVoiture (String marque, String modele, String couleur, Personnage proprietaire) {
        Voiture voiture = new Voiture(marque, modele, couleur, proprietaire);

    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
        if (idCompetence == 0) {
            reparerCarrosserie(voiture);
        } else if (idCompetence == 1) {
            reparerLeMoteur(voiture);
        } else if (idCompetence == 2) {
            repeindreLeVehicule(voiture);
        } else {
            System.out.println( " Entrée non valide, veuillez choisir une tâche entre : 0 - 1 - 2 ! ");
        }
    }

    // je crée les méthodes relatives aux différentes tâches
    public void reparerLeMoteur(Voiture voiture) {
        System.out.println( getPseudo() + " répare le moteur du véhicule. ");
        voiture.moteur.setPointDegats(100);  // remet les point de dégat au max après réparation
    }

    public void reparerCarrosserie(Voiture voiture) {
        System.out.println( getPseudo() + " répare la carrosserie du véhicule. ");
        voiture.setPointsDegats(100);
    }

    public void repeindreLeVehicule(Voiture voiture) {
        System.out.println( getPseudo() + " repeint le véhicule. ");
        Scanner scanner = new Scanner(System.in); // demander quelle couleur pour voiture
        System.out.println( " Veuillez choisir votre nouvelle couleur :  ");
        String nouvelleCouleur = scanner.nextLine();
        voiture.setCouleur(nouvelleCouleur); // couleur de la voiture changée !
    }

    @Override
    public void facturerClient() {
        System.out.println( getPseudo() + " a facturé le client . ");

    }


    // Guetteur et setteur pas sûr de l'utilité ?? dans ce code
    public String[] getCompetence() {
        return competence;
    }

    public void setCompetence(String[] competence) {
        this.competence = competence;
    }

}
