package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * La classe Coiffeur représente un coiffeur dans un jeu, héritant de la classe Personnage et implémentant l'interface Metiers.
 * Elle permet de gérer des services comme les coupes de cheveux et les extensions, et d'interagir avec le joueur.
 */
public class Coiffeur extends Personnage implements Metiers {

    private Scanner scanner;

    /**
     * Constructeur de class coiffeur
     *
     * @param pseudo
     * @param longueurCheveux
     * @param taille
     * @param sexe
     */
    public Coiffeur(String pseudo, int longueurCheveux, int taille, String sexe, Scanner scanner) {
        super(pseudo, longueurCheveux, taille, sexe);
        this.scanner = scanner != null ? scanner : new Scanner(System.in);
    }

    public Coiffeur(String pseudo, int longueurCheveux, int taille, String sexe) {
        this(pseudo, longueurCheveux, taille, sexe, new Scanner(System.in));
    }

    /**
     * Affiche le menu principal du salon de coiffure.
     */
    private void afficherMenuPrincipal(Personnage personnage) {
        System.out.println("*****************************");
        System.out.println("* Bienvenue dans notre Salon *");
        System.out.println("*****************************");
        System.out.println("Pseudo: " + personnage.getPseudo() + " | Longueur Cheveux:" + personnage.getLongueurCheveux() + " | Argent: " + personnage.getArgent());
        System.out.println("-------------------------------------------");

        System.out.println("Qu'est-ce que vous voulez faire:\n" +
                "1. Une Coupe\n" +
                "2. Une Extension\n" +
                "3. Back");
        System.out.print("Votre choix: ");
    }

    /**
     * Affiche le menu pour choisir le type de coupe de cheveux.
     */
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

    /**
     * Méthode principale permettant au joueur d'interagir avec le coiffeur.
     * Elle permet de choisir entre une coupe, des extensions, ou de quitter.
     *
     * @param personnage Le personnage qui interagit avec le coiffeur.
     */
    @Override
    public void listerCompetence(Personnage personnage) {
        int choisir;

        while (true) {
            try {
                afficherMenuPrincipal(personnage);
                choisir = scanner.nextInt();


                if (choisir < 1 || choisir > 3) {
                    System.out.println("Veuillez entrer un numéro entre 1 et 3!");
                    System.out.println("-------------------------------------------");
                    continue;
                }

                switch (choisir) {
                    case 1:
                    case 2:
                        System.out.println("Vous avez choisi -> " + ((choisir == 1) ? "Une Coupe" : "Une Extension"));
                        System.out.println("-------------------------------------------");
                        effectuerLeTravail(choisir, personnage, null);
                        break;
                    case 3:
                        System.out.println("Vous avez choisi -> Quitter");
                        return;     // Quitte la methode si l'utilisateur choisit de quitter.
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                scanner.nextLine();   // Consomme l'entree incorrecte.
            }
        }
    }

    /**
     * Effectue l'action correspondant à l'option choisie par le joueur (coupe ou extension).
     *
     * @param idCompetence L'identifiant de la compétence (1 pour coupe, 2 pour extension).
     * @param personnage   Le personnage auquel la compétence est appliquée.
     * @param voiture      Non utilisé dans cette classe.
     */
    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
        if (idCompetence == 1) {
            choisirTypeDeCoupe(personnage);
        } else if (idCompetence == 2) {
            poserExtensions(personnage);
        }
    }


    /**
     * Permet au joueur de choisir le type de coupe de cheveux.
     * La coupe de cheveux est appliquée au personnage.
     *
     * @param personnage Le personnage dont la coupe de cheveux sera modifiée.
     */
    public void choisirTypeDeCoupe(Personnage personnage) {

        int choisir;
        while (true) {
            try {
                afficherMenuCoupe();

                choisir = scanner.nextInt();
                System.out.println("-------------------------------------------");
                Type_Coupe coupeType = getTypeCoupe(choisir);

                if (coupeType != null) {
                    faireUneCoupe(coupeType, personnage);   // Applique la coupe choisie
                    facturer(personnage, coupeType);    // Facture la coupe
                    return;     // Quitte après avoir effectué la coupe.
                } else if (choisir == 6) {
                    return;      // Retour au menu précédent.
                } else {
                    System.out.println("Choix invalide pour le type de coupe.");
                    System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scanner.nextLine();     // Consomme l'entrée incorrecte.

            }
        }
    }


    /**
     * Applique la coupe de cheveux choisie au personnage.
     *
     * @param typeCoupe  Le type de coupe choisi.
     * @param personnage Le personnage dont la coupe de cheveux sera modifiée.
     */
    public void faireUneCoupe(Type_Coupe typeCoupe, Personnage personnage) {
        switch (typeCoupe) {
            case ZIDANE -> personnage.setLongueurCheveux(0);
            case MILITAIRE -> personnage.setLongueurCheveux(3);
            case COURT -> personnage.setLongueurCheveux(9);
            case MI_LONGS -> personnage.setLongueurCheveux(22);
            case LONGS -> personnage.setLongueurCheveux(40);
        }
    }

    /**
     * Retourne l'énumération Type_Coupe correspondant à l'option choisie par le joueur.
     *
     * @param choisir Le numéro de l'option choisie par le joueur.
     * @return Le type de coupe correspondant ou null si l'option est invalide.
     */
    public Type_Coupe getTypeCoupe(int choisir) {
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


    /**
     * Retourne le coût d'une coupe de cheveux en fonction du type choisi.
     *
     * @param coupeType Le type de coupe choisi.
     * @return Le coût associé à ce type de coupe.
     */
    public int getCostForCoupe(Type_Coupe coupeType) {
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


    /**
     * Permet d'ajouter des extensions de cheveux au personnage.
     * Le joueur choisit la longueur des extensions.
     *
     * @param personnage Le personnage auquel les extensions seront ajoutées.
     */
    public void poserExtensions(Personnage personnage) {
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
                    facturer(personnage, Type_Coupe.ZIDANE);    // Facture 1 cm d'extension
                    return;
                } else {

                    System.out.println("Quelle longueur d'extension souhaitez-vous ? (1 à 40 cm)");
                    longueur = scanner.nextInt();


                    if (longueur >= 30) {
                        coupeType = Type_Coupe.MI_LONGS;
                    } else if (longueur >= 20) {
                        coupeType = Type_Coupe.COURT;
                    } else if (longueur >= 1) {
                        coupeType = Type_Coupe.MILITAIRE;
                    }

                    if (longueur > 0 && longueur <= 40) {
                        if (personnage.getLongueurCheveux() + longueur <= 60) {
                            personnage.setLongueurCheveux(personnage.getLongueurCheveux() + longueur);
                            facturer(personnage, coupeType);    // Facture les extensions
                        } else {
                            System.out.println("La longueur totale des cheveux, extensions comprises, ne peut pas dépasser 60 cm.");
                            System.out.println("La longueur actuel est " + personnage.getLongueurCheveux());
                            continue;
                        }
                        return;
                    } else {
                        System.out.println("Veuillez entrer un nombre entre 1 et 40.");
                        System.out.println("-------------------------------------------");
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scanner.nextLine();      // Consomme l'entrée incorrecte.
            }
        }
    }


    /**
     * Effectue la facturation d'une coupe ou extension.
     *
     * @param personnage Le personnage qui paie pour la coupe ou l'extension.
     * @param coupeType  Le type de coupe effectué.
     */
    public void facturer(Personnage personnage, Type_Coupe coupeType) {
        int cost = getCostForCoupe(coupeType);
        if (payer(personnage, this, cost)) {
            System.out.println(this.getPseudo() + " made this client " + personnage.getPseudo() + " pay " + cost);
            facturerClient();   // Appelle la méthode de facturation finale.
        }
    }


    /**
     * Finalise la facturation auprès du client.
     */
    @Override
    public void facturerClient() {
        System.out.println("See you soon!");
        System.out.println("-------------------------------------------");
    }

    /**
     * Méthode de l'interface Metiers qui ne doit pas être utilisée ici.
     */
    @Override
    public void listerCompetence() {
        System.out.println("Error! You need to use another method!");
    }
}
