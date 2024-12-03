//package org.example;
//
//import java.util.InputMismatchException;
//import java.util.Scanner;
//
//public class Coiffeur extends Personnage implements Metiers {
//
//
//    public Coiffeur(String pseudo, int longueurCheveux, int taille, String sexe) {
//        super(pseudo, longueurCheveux, taille, sexe);
//    }
//
//    @Override
//    public void listerCompetence(Personnage personnage) {
//        int choisir = 0;
//        Scanner s = new Scanner(System.in);
//
//        while (true) {
//            try {
//                System.out.println("Bienvenue dans notre Salon: \n" +
//                        "Qu'est-ce que vous voulez faire: \n" +
//                        "1. Une Coupe\n" +
//                        "2. Une Extension\n" +
//                        "3. Quitter\n" +
//                        "Votre choix: ");
//
//                System.out.println(personnage);
//                System.out.println(this);
//                choisir = s.nextInt();
//
//
//                if (choisir < 1 || choisir > 3) {
//                    System.out.println("Veuillez entrer un numéro entre 1 et 3!");
//                    continue;
//                }
//
//                switch (choisir) {
//                    case 1:
//                        System.out.println("Vous avez choisi -> Une Coupe");
//                        effectuerLeTravail(choisir, personnage, null);
//                        break;
//                    case 2:
//                        System.out.println("Vous avez choisi -> Une Extension");
//                        effectuerLeTravail(choisir, personnage, null);
//                        break;
//                    case 3:
//                        System.out.println("Vous avez choisi -> Quitter");
//                        return;
//                }
//
//            } catch (InputMismatchException e) {
//                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
//                s.nextLine();
//            }
//        }
//    }
//
//    @Override
//    public void listerCompetence() {
//        System.out.println("Error! You need to use another method!");
//    }
//
//    @Override
//    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
//        Scanner scanner = new Scanner(System.in);
//        int choisir = 0;
//        String besoin = "";
//
//        if (idCompetence == 1) {
//            while (true) {
//                try {
//                    System.out.println("Type de coupe présent dans notre boutique:\n" +
//                            "1. A la Zidane (0cm)\n" +
//                            "2. Militaire (3cm)\n" +
//                            "3. Courts (9cm)\n" +
//                            "4. Mi-longs (22cm)\n" +
//                            "5. Longs(40cm)\n" +
//                            "6. Back");
//
//                    choisir = scanner.nextInt();
//
//                    Type_Coupe coupeType = null;
//                    switch (choisir) {
//                        case 1:
//                            coupeType = Type_Coupe.ZIDANE;
//                            faireUneCoupe(coupeType, personnage);
//                            if (payer(personnage, this, 5)) {
//                                System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + 5);
//                                facturerClient();
//                            }
//                            System.out.println(personnage);
//                            return;
//                        case 2:
//                            coupeType = Type_Coupe.MILITAIRE;
//                            faireUneCoupe(coupeType, personnage);
//                            if (payer(personnage, this, (3 * 2))) {
//                                System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + (3 * 2));
//                                facturerClient();
//                            }
//                            System.out.println(personnage);
//                            return;
//                        case 3:
//                            coupeType = Type_Coupe.COURT;
//                            faireUneCoupe(coupeType, personnage);
//                            if (payer(personnage, this, (9 * 2))) {
//                                System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + (9 * 2));
//                                facturerClient();
//                            }
//
//                            System.out.println(personnage);
//                            return;
//                        case 4:
//                            coupeType = Type_Coupe.MI_LONGS;
//                            faireUneCoupe(coupeType, personnage);
//                            if (payer(personnage, this, (22 * 2))) {
//                                System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + (22 * 2));
//                                facturerClient();
//                            }
//                            System.out.println(personnage);
//                            return;
//                        case 5:
//                            coupeType = Type_Coupe.LONGS;
//                            faireUneCoupe(coupeType, personnage);
//                            if (payer(personnage, this, (40 * 2))) {
//                                System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + (40 * 2));
//                                facturerClient();
//                            }
//                            System.out.println(personnage);
//                            return;
//                        case 6:
//                            return;
//                        default:
//                            System.out.println("Choix invalide pour le type de coupe.");
//                            break;
//                    }
//                } catch (InputMismatchException e) {
//                    System.out.println("Entrée invalide! Veuillez entrer un numéro.");
//                    scanner.nextLine();
//                }
//            }
//        } else if (idCompetence == 2) {
//            while (true) {
//                try {
//                    if (personnage.getLongueurCheveux() >= 60) {
//                        System.out.println("Your hair are long enough. You need to cut them first!");
//                        return;
//                    } else if (personnage.getLongueurCheveux() == 59) {
//                        System.out.println("You can only get 1 centimeter of hair extensions.");
//                        personnage.setLongueurCheveux(personnage.getLongueurCheveux() + 1);
//                        if (payer(personnage, this, (1*2))) {
//                            System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + (1*2));
//                            facturerClient();
//                        }
//                        return;
//                    } else {
//                        System.out.println("Quelle est la longueur d'extension que vous voulez ?\n" +
//                                "Choisissez un nombre de 1 à " + (60 - personnage.getLongueurCheveux()));
//                        choisir = scanner.nextInt();
//                        if (choisir > 0 && choisir <= 60) {
//                            poserExtesions(choisir, personnage);
//                            if (payer(personnage, this, ((60 - personnage.getLongueurCheveux())*2))) {
//                                System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + ((60 - personnage.getLongueurCheveux())*2));
//                                facturerClient();
//                            }
//                            return;
//                        } else {
//                            System.out.println("Inserir un numéro de 1 à " + (60 - personnage.getLongueurCheveux()));
//                            System.out.println("Vous avez choisi une extension de " + choisir + " cm.");
//                            continue;
//                        }
//                    }
//                } catch (InputMismatchException e) {
//                    System.out.println("Entrée invalide! Veuillez entrer un numéro.");
//                    scanner.nextLine();
//                }
//            }
//        }
//    }
//
//
//    @Override
//    public void facturerClient() {
//        System.out.println("See you soon!");
//    }
//
//
//    public void faireUneCoupe(Type_Coupe typeCoupe, Personnage personnage) {
//        switch (typeCoupe) {
//            case ZIDANE -> personnage.setLongueurCheveux(0);
//            case MILITAIRE -> personnage.setLongueurCheveux(3);
//            case COURT -> personnage.setLongueurCheveux(9);
//            case MI_LONGS -> personnage.setLongueurCheveux(22);
//            case LONGS -> personnage.setLongueurCheveux(40);
//        }
//    }
//
//    public void poserExtesions(int longueur, Personnage personnage) {
//
//        personnage.setLongueurCheveux(personnage.getLongueurCheveux() + longueur);
//
//        if (personnage.getLongueurCheveux() > 60) {
//            personnage.setLongueurCheveux(60);
//        }
//    }
//}
