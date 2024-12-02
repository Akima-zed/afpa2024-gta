package org.example;

import java.util.Scanner;

public class Main {

    public static String prendrePseudo(){
        Scanner scannerNomJoueur = new Scanner(System.in);
        System.out.println("Veuillez entrer votre pseudo !");
        return scannerNomJoueur.nextLine();
    }

    public static int tailleCheveux(){
        System.out.println("Voulez-vous des cheveux longs ou courts ?");
        Scanner scannerCheveux = new Scanner(System.in);
        String longueurCheveuxString = scannerCheveux.nextLine().toLowerCase();
            if (longueurCheveuxString.equals("courts") || longueurCheveuxString.equals("court")) {
                return 5;
            } else if (longueurCheveuxString.equals("longs") || longueurCheveuxString.equals("long")) {
                return 30;
            } else {
                System.out.println("Eh ba il sera chauve Michel, et hop !");
                return 0;
            }
    }

    public static int tailleJoueur(){
        System.out.println("Êtes-vous plutôt grand ou petit ?");
        Scanner scannerTaille = new Scanner(System.in);
        String tailleJoueur = scannerTaille.nextLine().toLowerCase();
        if (tailleJoueur.equals("petit")){
            return 155;
        } else if (tailleJoueur.equals("grand")) {
            return 180;
        }
        else {
            System.out.println("Eh ba vous serez  vraiment petit, vlan !");
            return 69;
        }
    }

    public static String genreJoueur(){
        System.out.println("Voulez-vous être un homme ou une femme ?");
        Scanner scannerGenre = new Scanner(System.in);
        String genreJoueur = scannerGenre.nextLine().toLowerCase();
        if(genreJoueur.equals("homme")){
            return "homme";
        } else if (genreJoueur.equals("femme")) {
            return "femme";
        }
        else {
            System.out.println("Pourquoi vous voulez toujours chercher la petite bête dit donc ???");
            return "non-binaire";
        }
    }

    public static void main(String[] args) {

        System.out.println("Bienvenue sur notre SUPER GTA WOW :emoji rigolo ici: \n");
        String pseudoJoueur = prendrePseudo();
        int longueurCheveuxJoueur = tailleCheveux();
        int tailleJoueur = tailleJoueur();
        String genreJoueur = genreJoueur();
        Personnage joueur = new Personnage(pseudoJoueur, longueurCheveuxJoueur, tailleJoueur, genreJoueur);
        Voiture voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "grise", joueur);
    }
}