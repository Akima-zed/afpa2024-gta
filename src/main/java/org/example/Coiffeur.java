package org.example;

import java.util.Scanner;

public class Coiffeur extends Personnage implements Metiers{



    public Coiffeur(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);
    }

    public void afficher(Personnage personnage){

    }

    @Override
    public void listerCompetence() {

        String besoin = "";
        int choixJuer = 0;
        int choisir = 0;
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("Bienvenuie dans notre Salon: \n" +
                    "Qu'est-ce que vous voulez faire: \n" +
                    "1. Une Coupe\n" +
                    "2. Une Extension\n" +
                    "3. Quitter\n" +
                    "" +
                    "Votre choix: ");

            choisir = s.nextInt();
            switch (choisir) {
                case 1:
                    choixJuer = 1;
                    System.out.println("Vous avez choisi -> Une Coupe");
                    effectuerLeTravail(1, personna, null);
                    break;
                case 2:
                    choixJuer = 2;
                    System.out.println("Vous avez choisi -> Une Extension");
                    break;
                case 3:
                    System.out.println("Vous avez choisi -> Quitter");
                    return;
                default:
                    System.out.println("Inserir un numéro de 1 a 3!");
                    continue;
            }
            if (choixJuer != 0) break;
        }

        while (true) {
            switch (choixJuer) {
                case 1:
            }
        }
    }
    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture){
        Scanner scanner = new Scanner(System.in);
        int choisir = 0;
        String besoin = "";
        if (idCompetence == 1){
            while(true){
                System.out.println("Type de coupe present dans notre boutique:\n" +
                        "1. A la Zidane (0cm)\n" +
                        "2. Militaire (3cm)\n" +
                        "3. Courts (9cm)\n" +
                        "4. Mi-longs (22cm)\n" +
                        "5. Longs(40cm)");

                choisir = scanner.nextInt();

                Type_Coupe coupeType = null;
                switch (choisir) {
                    case 1:
                        coupeType = Type_Coupe.ZIDANE;
                            faireUneCoupe(coupeType, personnage);
                        break;
                    case 2:
                        coupeType = Type_Coupe.MILITAIRE;
//                            faireUneCoupe(coupeType);
                        break;
                    case 3:
                        coupeType = Type_Coupe.COURT;
//                            faireUneCoupe(coupeType);
                        break;
                    case 4:
                        coupeType = Type_Coupe.MI_LONGS;
//                            faireUneCoupe(coupeType);
                        break;
                    case 5:
                        coupeType = Type_Coupe.LONGS;
//                            faireUneCoupe(coupeType);
                        break;
                    default:
                        System.out.println("Choix invalide pour le type de coupe.");
                        continue;
                }

                System.out.println("Vous avez choisi -> " + coupeType);
            }
        } else if (idCompetence == 2) {
            while (true) {
                System.out.println("Quelle est la longueur d'extension que vous voulez ?\n" +
                        "Choisissez un nombre de 1 à 40");
                choisir = scanner.nextInt();
                if (choisir > 0 && choisir <= 40) {
//                    poserExtesions(choisir);
                    facturerClient();
                    return;
                } else {
                    System.out.println("Inserir un numéro de 1 a 40!");
                    System.out.println("Vous avez choisi une extension de " + choisir + " cm.");
                    break;
                }
            }
        }

        System.out.println("Est-ce que vous avez besoin d'autre chose ? ");
        System.out.println("Choisir oui/non");
        besoin = scanner.nextLine();
        if (besoin.toLowerCase().equals("oui")){
            break;
        }else {
            return;
        }
        facturerClient();
    }

    @Override
    public void facturerClient() {
        System.out.println( this.getPseudo() + " a facturé le client ." );
    }

    public void faireUneCoupe(Type_Coupe typeCoupe, Personnage personnage){
        switch (typeCoupe){
            case ZIDANE -> personnage.setLongueurCheveux(0);
            case MILITAIRE -> personnage.setLongueurCheveux(3);
            case COURT -> personnage.setLongueurCheveux(9);
            case MI_LONGS -> personnage.setLongueurCheveux(22);
            case LONGS -> personnage.setLongueurCheveux(40);
        }
    }

    public void poserExtesions(int longueur, Personnage personnage) {
        // TODO Need to change the logic and to verify the length of the hair of the personnage first
        //    and then i can give the user to enter a number based on it's hair length
        if (longueur < 0){
            longueur = 0;
        } else if (longueur > 40){
            longueur = 40;
        }
        personnage.setLongueurCheveux(personnage.getLongueurCheveux() + longueur);

        if (personnage.getLongueurCheveux() > 60){
            personnage.setLongueurCheveux(60);
        }
    }
}
