package org.example;

import java.util.Scanner;

public class Coiffeur extends Personnage implements Metiers{
    public Coiffeur(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);
    }

    @Override
    public void listerCompetence() {
        int choixJuer = 0;
        Scanner s = new Scanner(System.in);
        while(true){
            System.out.println("Bienvenuie dans notre Salon: \n" +
                    "Qu'est-ce que vous voulez faire: \n" +
                    "1. Une Coupe\n" +
                    "2. Une Extension\n" +
                    "3. Quitter\n" +
                    "" +
                    "Votre choix: ");

            int choisir = s.nextInt();
            switch (choisir){
                case 1:
                    choixJuer = 1;
                    System.out.println("Vous avez choisi -> Une Coupe");
                    return;
                case 2:
                    choixJuer = 2;
                    System.out.println("Vous avez choisi -> Une Extension");
                    return;
                case 3:
                    System.out.println("Vous avez choisi -> Quitter");
                    return;
                default:
                    System.out.println("Inserir un numéro de 1 a 3!");
            }
        }

        String typeCoupeString = "";
        Scanner typeCoupe = new Scanner(System.in);
        while (true){
            switch (choixJuer){
                case 1:
                    System.out.println("Type de coupe present dans notre boutique:\n" +
                            "1. A la Zidane (0cm)\n" +
                            "2. Militaire (3cm)\n" +
                            "3. Courts (9cm)\n" +
                            "4. Mi-longs (22cm)\n" +
                            "5. Longs(40cm)");
                case 2:
                    System.out.println("Quelle est la longueur d'extension que vous voulez ?\n" +
                            "choisissez un nombre de 1 à 40");


            }
        }

    }
    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture){

    }

    @Override
    public void facturerClient() {

    }

    public void faireUneCoupe(Type_Coupe typeCoupe){
        switch (typeCoupe){
            case ZIDANE -> longueurCheveux = 0;
            case MILITAIRE -> longueurCheveux = 3;
            case COURT -> longueurCheveux = 9;
            case MI_LONGS -> longueurCheveux = 22;
            case LONGS -> longueurCheveux = 40;
        }
    }

    public void poserExtesions(int longueur) {
        if (longueur < 0){
            longueur = 0;
        } else if (longueur > 40){
            longueur = 40;
        }
        longueurCheveux += longueur;

        if (longueurCheveux > 60){
            longueurCheveux = 60;
        }
    }
}
