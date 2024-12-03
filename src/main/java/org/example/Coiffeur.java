package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Coiffeur extends Personnage implements Metiers {


    public Coiffeur(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);
    }

    private void afficherMenuPrincipal() {
        System.out.println("*****************************");
        System.out.println("* Bienvenue dans notre Salon *");
        System.out.println("*****************************");
        System.out.println("Qu'est-ce que vous voulez faire: \n" +
                "1. Une Coupe\n" +
                "2. Une Extension\n" +
                "3. Quitter");
        System.out.print("Votre choix: ");
    }

    private void afficherMenuCoupe() {
        System.out.println("Type de coupe disponible dans notre boutique:\n" +
                "1. A la Zidane (0cm)\n" +
                "2. Militaire (3cm)\n" +
                "3. Courts (9cm)\n" +
                "4. Mi-longs (22cm)\n" +
                "5. Longs (40cm)\n" +
                "6. Back");
        System.out.print("Choisissez le type de coupe: ");
    }

    @Override
    public void listerCompetence(Personnage personnage) {
        int choisir;
        Scanner s = new Scanner(System.in);

        while (true) {
            try {
                afficherMenuPrincipal();

                choisir = s.nextInt();

                if (choisir < 1 || choisir > 3) {
                    System.out.println("Veuillez entrer un numéro entre 1 et 3!");
                    continue;
                }

                switch (choisir) {
                    case 1:
                    case 2:
                        System.out.println("Vous avez choisi -> " + ((choisir == 1) ? "Une Coupe" : "Une Extension"));
                        effectuerLeTravail(choisir, personnage, null);
                        break;
                    case 3:
                        System.out.println("Vous avez choisi -> Quitter");
                        return;
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                s.nextLine();
            }
        }
    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
        if (idCompetence == 1) {
            choisirTypeDeCoupe(personnage);
        } else if (idCompetence == 2) {
            poserExtensions(personnage);
        }
    }

    private void choisirTypeDeCoupe(Personnage personnage) {
        Scanner scanner = new Scanner(System.in);

        int choisir;
        while (true) {
            try {
                afficherMenuCoupe();

                choisir = scanner.nextInt();
                Type_Coupe coupeType = getTypeCoupe(choisir);

                if (coupeType != null) {
                    faireUneCoupe(coupeType, personnage);
                    facturer(personnage, coupeType);
                    return;
                } else if (choisir == 6) {
                    return;
                } else {
                    System.out.println("Choix invalide pour le type de coupe.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                scanner.nextLine();

            }

        }
    }

    public void faireUneCoupe(Type_Coupe typeCoupe, Personnage personnage) {
        switch (typeCoupe) {
            case ZIDANE -> personnage.setLongueurCheveux(0);
            case MILITAIRE -> personnage.setLongueurCheveux(3);
            case COURT -> personnage.setLongueurCheveux(9);
            case MI_LONGS -> personnage.setLongueurCheveux(22);
            case LONGS -> personnage.setLongueurCheveux(40);
        }
    }

    private Type_Coupe getTypeCoupe(int choisir) {
        switch (choisir) {
            case 1:
                return Type_Coupe.ZIDANE;
            case 2:
                return Type_Coupe.MILITAIRE;
            case 3:
                return Type_Coupe.COURT;
            case 4:
                return Type_Coupe.MI_LONGS;
            case 5:
                return Type_Coupe.LONGS;
            default:
                return null;
        }
    }

    private int getCostForCoupe(Type_Coupe coupeType) {
        switch (coupeType) {
            case ZIDANE:
                return 5;
            case MILITAIRE:
                return 6;
            case COURT:
                return 18;
            case MI_LONGS:
                return 44;
            case LONGS:
                return 80;
            default:
                return 0;
        }
    }

    private void poserExtensions(Personnage personnage) {
        Scanner scanner = new Scanner(System.in);
        int longueur;
        Type_Coupe coupeType = null;
        while (true) {
            try {
                if (personnage.getLongueurCheveux() >= 60) {
                    System.out.println("Vos cheveux sont déjà assez longs. Vous devez les couper avant d'ajouter des extensions.");
                    return;
                } else if (personnage.getLongueurCheveux() == 59) {
                    System.out.println("Vous pouvez seulement ajouter 1 cm d'extensions.");
                    personnage.setLongueurCheveux(personnage.getLongueurCheveux() + 1);
                    facturer(personnage, Type_Coupe.ZIDANE);
                    return;
                } else {

                    System.out.println("Quelle longueur d'extension souhaitez-vous ? (1 à 40 cm)");
                    longueur = scanner.nextInt();


                    if (longueur >= 30){
                        coupeType = Type_Coupe.MI_LONGS;
                    } else if (longueur >= 20){
                        coupeType = Type_Coupe.COURT;
                    } else if (longueur >= 1){
                        coupeType = Type_Coupe.MILITAIRE;
                    }

                    if (longueur > 0 && longueur <= 40) {
                        if (personnage.getLongueurCheveux() + longueur <= 60) {
                            personnage.setLongueurCheveux(personnage.getLongueurCheveux() + longueur);
                            facturer(personnage, coupeType);
                        } else {
                            System.out.println("La longueur totale des cheveux, extensions comprises, ne peut pas dépasser 60 cm.");
                            System.out.println("La longueur actuel est " + personnage.getLongueurCheveux());
                            continue;
                        }
                        return;
                    } else {
                        System.out.println("Veuillez entrer un nombre entre 1 et 40.");
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                scanner.nextLine();
            }
        }
    }

    private void facturer(Personnage personnage, Type_Coupe coupeType) {
        int cost = getCostForCoupe(coupeType);
        if (payer(personnage, this, cost)) {
            System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + cost);
            facturerClient();
        }
    }


    @Override
    public void facturerClient() {
        System.out.println("See you soon!");
    }

    @Override
    public void listerCompetence() {
        System.out.println("Error! You need to use another method!");
    }
}
