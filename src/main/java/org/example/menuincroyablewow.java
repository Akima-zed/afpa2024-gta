package org.example;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Cette classe représente le système de menu principal du jeu, offrant au joueur plusieurs choix et options telles que créer une nouvelle partie,
 * gérer les véhicules, visiter divers endroits (comme le coiffeur ou le garagiste), et interagir avec les personnages du jeu.
 */
public class menuincroyablewow {


    // ----------------------- AFFICHAGE ----------------------------------

    /**
     * Affiche le menu principal du jeu, où le joueur peut commencer une nouvelle partie ou quitter.
     */
    public static void menuPrincipal() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("*****************************");
        System.out.println("* Bienvenue dans notre jeu *");
        System.out.println("\n" +
                " ██████╗████████╗ █████╗     ██████╗  ██████╗  ██████╗ \n" +
                "██╔════╝╚══██╔══╝██╔══██╗    ██╔══██╗██╔═══██╗██╔═══██╗\n" +
                "██║  ███╗  ██║   ███████║    ██████╔╝██║   ██║██║   ██║\n" +
                "██║   ██║  ██║   ██╔══██║    ██╔═══╝ ██║   ██║██║   ██║\n" +
                "╚██████╔╝  ██║   ██║  ██║    ██║     ╚██████╔╝╚██████╔╝\n" +
                " ╚═════╝   ╚═╝   ╚═╝  ╚═╝    ╚═╝      ╚═════╝  ╚═════╝ ");
        System.out.println("*****************************");

        while (true) {
            try {
                System.out.println("Qu'est-ce que vous voulez faire: \n" +
                        "1. New Game\n" +
                        "2. Quitter");
                System.out.print("Votre choix: ");
                int choisir = scanner.nextInt();

                switch (choisir) {
                    case 1:
                        newGame();
                        break;
                    case 2:
                        System.out.println("-------------------------------------------");
                        return;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Option invalide. Essayez encore.");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scanner.nextLine();
            }
        }
    }

    /**
     * Lance une nouvelle partie où le joueur peut créer un personnage, personnaliser son apparence et son environnement.
     */
    private static void newGame() {
        Scanner scanner = new Scanner(System.in);
        Personnage personnage = null;
        System.out.println("-------------------------------------------");
        System.out.println("\t\t\t\tNew Game");
        System.out.println("-------------------------------------------");

        while (true) {
            try {

                System.out.println("Qu'est-ce que vous voulez faire: \n" +
                        "1. Create Character\n" +
                        "2. Back");
                System.out.print("Votre choix: ");
                int choisir = scanner.nextInt();
                switch (choisir) {
                    case 1:
                        personnage = creerPersonnage();
                        habillerPersonnage(personnage);
                        return;
                    case 2:
                        System.out.println("-------------------------------------------");
                        return;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Option invalide. Essayez encore.");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scanner.nextLine();
            }
        }
    }

    /**
     * Affiche le menu du joueur permettant d'interagir avec divers personnages et objets du jeu (véhicules, coiffeur, garagiste).
     *
     * @param personnage L'objet représentant le personnage du joueur.
     */
    public static void menuJoueur(Personnage personnage) {
        Scanner scanner = new Scanner(System.in);
        org.example.Coiffeur coiffeur = new org.example.Coiffeur("Maria", 60, 160, "Femme");
        Garagiste garagiste = new Garagiste("Toto", 0, 170, "Homme");
        Voiture voiture = null;

        for (Vehicules vehicule : personnage.getVehicules()) {
            if (vehicule instanceof Voiture) {
                voiture = (Voiture) vehicule;
            }
        }

        while (true) {
            try {
                System.out.println("\t\t\tMenu du Joueur");
                System.out.println("-------------------------------------------");
                ;
                System.out.println("Qu'est-ce que vous voulez faire:\n" +
                        "1. Menu Vehicules\n" +
                        "2. Aller chez Coiffeur\n" +
                        "3. Aller chez Garagiste\n" +
                        "4. Back");
                System.out.print("Votre choix: ");
                int choisir = scanner.nextInt();
                switch (choisir) {
                    case 1:
                        System.out.println("Vous avez choisi -> Menu Vehicules");
                        System.out.println("-------------------------------------------");
                        menuVehicules(personnage);
                        break;
                    case 2:
                        System.out.println("Vous avez choisi -> Aller chez Coiffeur");
                        System.out.println("-------------------------------------------");
                        coiffeur.listerCompetence(personnage);
                        break;
                    case 3:
                        System.out.println("Vous avez choisi -> Aller chez Garagiste");
                        System.out.println("-------------------------------------------");
                        garagiste.menu(personnage, voiture);
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Option invalide. Essayez encore.");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scanner.nextLine();
            }
        }
    }

    /**
     * Affiche un menu permettant au joueur de choisir une action à réaliser avec ses véhicules.
     * Il offre des options pour choisir un type de véhicule spécifique ou afficher une liste des véhicules disponibles.
     *
     * @param joueur Le joueur dont les véhicules seront affichés et sélectionnés.
     */
    public static void menuVehicules(Personnage joueur) {
        Scanner scannerVehicules = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\t\t\tMenu Vehicules !");
                System.out.println("-------------------------------------------");
                System.out.println("Que voulez-vous faire aujourd'hui ?");
                System.out.println("1. Choisir Une Voiture");
                System.out.println("2. Choisir Un Avion");
                System.out.println("3. Choisir Un Bateau");
                System.out.println("4. Choisir Une Moto");
                System.out.println("5. Choisir Un Camion");
                System.out.println("6. Liste des véhicules disponibles");
                System.out.println("7. Créer un nouveau véhicule");
                System.out.println("8. Back");
                System.out.print("Votre choix: ");
                int choixScanner = scannerVehicules.nextInt();

                if (choixScanner >= 1 && choixScanner <= 6) {
                    System.out.println("Vous avez choisi -> " + (choixScanner == 1 ? "Une Voiture" :
                            (choixScanner == 2 ? "Une Avion" :
                                    (choixScanner == 3 ? "Une Bateau" :
                                            (choixScanner == 4 ? "Une Moto ?" :
                                                    (choixScanner == 5 ? "Une Camion" : "Liste des véhicules disponibles"))))));
                    System.out.println("-------------------------------------------");
                    afficherVehicules(joueur, choixScanner);
                    break;
                } else if (choixScanner == 7) {
                    creerVehicule(joueur);
                    break;
                } else if (choixScanner == 8) {
                    break;
                } else {
                    System.out.println("Veuillez choisir un nombre valide svp !");
                    System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerVehicules.nextLine();
            }
        }
    }

    /**
     * Méthode pour afficher les véhicules disponibles par type et ensuite pouvoir les choisir
     *
     * @param joueur      Le joueur qui possède ces véhicules
     * @param information Aucune idée
     */
    public static void afficherVehicules(Personnage joueur, int information) {
        int compt = 1;
        List<Vehicules> vehiculesList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        if (joueur.getVehicules().isEmpty()) {
            System.out.println("Vous n'avez aucun véhicule en votre possession.");
        } else {
            if (information == 1) {
                System.out.println("\t\t\tMenu Voiture");
                System.out.println("-------------------------------------------");
            } else if (information == 2) {
                System.out.println("\t\t\tMenu Avion");
                System.out.println("-------------------------------------------");
            } else if (information == 3) {
                System.out.println("\t\t\tMenu Bateau");
                System.out.println("-------------------------------------------");
            } else if (information == 4) {
                System.out.println("\t\t\tMenu Moto");
                System.out.println("-------------------------------------------");
            } else if (information == 5) {
                System.out.println("\t\t\tMenu Moto");
                System.out.println("-------------------------------------------");
            } else if (information == 6) {
                System.out.println("Liste des véhicules disponibles pour " + joueur.getPseudo() + " : ");
                System.out.println("-------------------------------------------");
            }

            for (Vehicules vehicules : joueur.getVehicules()) {
                switch (information) {
                    case 1:
                        if (vehicules instanceof Voiture) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 2:
                        if (vehicules instanceof Avion) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 3:
                        if (vehicules instanceof Bateau) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 4:
                        if (vehicules instanceof Moto) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 5:
                        if (vehicules instanceof Camion) {
                            System.out.print(compt + " \t ");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 6:
                        System.out.print(compt + "\t" + vehicules.getClass().getSimpleName() + ":\t");
                        vehicules.afficherInfosVehicule();
                        compt++;
                        break;
                }
            }
        }

        if (information == 6) {
            System.out.println("\nPress any button to return to the main vehicle menu!");
            scanner.nextLine();
            System.out.println("-------------------------------------------");
            return;
        } else {
            while (true) {
                try {
                    System.out.println("-------------------------------------------");
                    System.out.println("Souhaitez-vous :");
                    System.out.println("1 - \tSélectionner un véhicule");
                    System.out.println("2 - \tBack");
                    Scanner scannerChoixVoiture = new Scanner(System.in);
                    System.out.print("Votre choix: ");
                    int choixMenuVehicules = scannerChoixVoiture.nextInt();
                    switch (choixMenuVehicules) {
                        case 1:
                            System.out.println("Vous avez choisi -> Sélectionner un véhicule");
                            System.out.println("-------------------------------------------");
                            menuVehiculesAvance(vehiculesList, joueur);
                            return;
                        case 2:
                            System.out.println("Vous avez choisi -> Retourner au menu principal");
                            System.out.println("-------------------------------------------");
                            return;
                        default:
                            System.out.println("Veuillez choisir un nombre valide svp !");
                    }
                } catch (InputMismatchException | IndexOutOfBoundsException e) {
                    System.out.println("-------------------------------------------");
                    System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                }
            }
        }
    }

    /**
     * Nous permet de pouvoir choisir un véhicule
     *
     * @param vehiculesList La liste des véhicules disponibles à choisir
     * @param joueur        Le joueur qui possède ces véhicules qu'on va passer aux autres méthodes
     */
    public static void menuVehiculesAvance(List<Vehicules> vehiculesList, Personnage joueur) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Select the car: ");
        int selection = scanner.nextInt();
        int positionVoiture = selection - 1;
        if (vehiculesList.get(positionVoiture) == null) {
            System.out.println("This car dont exist!");
        } else {
            menuVehicules(vehiculesList.get(positionVoiture), joueur);
        }
    }

    /**
     * Affiche les méthodes disponibles pour un véhicule
     *
     * @param vehicule Le véhicule qu'on va utiliser
     * @param joueur   Le joueur qui va le faire
     */
    public static void menuVehicules(Vehicules vehicule, Personnage joueur) {
        Scanner scannerVehicule = new Scanner(System.in);
        System.out.println("-------------------------------------------");
        System.out.println("Que voulez-vous faire avec votre " + vehicule.getMarque() + " - " + vehicule.getModele() + " ?");
        while (true) {
            try {
                vehicule.afficherMethodes();
                System.out.print("Que voulez-vous faire ? ");
                int choixMenuVehicules = scannerVehicule.nextInt();
                switch (choixMenuVehicules) {
                    case 1:
                        System.out.println("Vous avez choisi -> Afficher les informations du vehicule");
                        System.out.println("-------------------------------------------");
                        vehicule.afficherVehicule();
                        break;
                    case 2:
                        System.out.println("Vous avez choisi -> Conduire");
                        System.out.println("-------------------------------------------");
                        vehicule.conduire(joueur);
                        break;
                    case 3:
                        System.out.println("Vous avez choisi -> Sortir du vehicule");
                        System.out.println("-------------------------------------------");
                        vehicule.sortirVehicule(joueur);
                        break;
                    case 4:
                        System.out.println("Vous avez choisi -> Foncer dans un lac");
                        System.out.println("-------------------------------------------");
                        vehicule.tomberEau();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Choisissez un bon numéro par pitié");
                        System.out.println("-------------------------------------------");

                }
            } catch (InputMismatchException | IndexOutOfBoundsException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerVehicule.nextLine();
            }
        }
    }

    /**
     * Permet juste de créer un véhicule et l'ajouter à l'inventaire du joueur
     *
     * @param joueur Le joueur qui va recevoir le véhicule
     */
    public static void creerVehicule(Personnage joueur) {

        Scanner scannerCreaVehicules = new Scanner(System.in);

        System.out.println("-------------------------------------------");
        System.out.println("\t\t\tMenu Création Véhicules!");
        System.out.println("-------------------------------------------");

        while (true) {
            System.out.println("Ici, vous pouvez créer :");
            System.out.println("1. Une Voiture");
            System.out.println("2. Un Avion");
            System.out.println("3. Un Bateau");
            System.out.println("4. Un Camion");
            System.out.println("5. Une Moto");
            System.out.println("6. Back");
            System.out.print("Que choisissez-vous ? ");
            int choixCreaVehicules = scannerCreaVehicules.nextInt();
            System.out.println("-------------------------------------------");
            try {
                switch (choixCreaVehicules) {
                    case 1:
                        MarqueVehicules marqueVoiture = creerVoiture();
                        String couleurVoiture = choixCouleurVehicule();
                        ModeleVehicules modeleVoiture = choixModele();
                        joueur.getVehicules().add(new Voiture(marqueVoiture, modeleVoiture, couleurVoiture, joueur));
                        System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueVoiture.toString() + " "
                                + modeleVoiture.toString() + " de couleur " + couleurVoiture + " !");
                        System.out.println("-------------------------------------------");
                        break;
                    case 2:
                        // Taper ça 5 fois et juste modifier un mot ça m'a rendu fou sachez-le
                        MarqueVehicules marqueAvion = creerAvion();
                        String couleurAvion = choixCouleurVehicule();
                        ModeleVehicules modeleAvion = choixModele();
                        joueur.getVehicules().add(new Avion(marqueAvion, modeleAvion, couleurAvion, joueur));
                        System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueAvion.toString() + " "
                                + modeleAvion.toString() + " de couleur " + couleurAvion + " !");
                        System.out.println("-------------------------------------------");
                        break;
                    case 3:
                        MarqueVehicules marqueBateau = creerBateau();
                        String couleurBateau = choixCouleurVehicule();
                        ModeleVehicules modeleBateau = choixModele();
                        joueur.getVehicules().add(new Bateau(marqueBateau, modeleBateau, couleurBateau, joueur));
                        System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueBateau.toString() + " "
                                + modeleBateau.toString() + " de couleur " + couleurBateau + " !");
                        System.out.println("-------------------------------------------");
                        break;
                    case 4:
                        MarqueVehicules marqueCamion = creerCamion();
                        String couleurCamion = choixCouleurVehicule();
                        ModeleVehicules modeleCamion = choixModele();
                        joueur.getVehicules().add(new Camion(marqueCamion, modeleCamion, couleurCamion, joueur));
                        System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueCamion.toString() + " "
                                + modeleCamion.toString() + " de couleur " + couleurCamion + " !");
                        System.out.println("-------------------------------------------");
                        break;
                    case 5:
                        MarqueVehicules marqueMoto = creerMoto();
                        String couleurMoto = choixCouleurVehicule();
                        ModeleVehicules modeleMoto = choixModele();
                        joueur.getVehicules().add(new Moto(marqueMoto, modeleMoto, couleurMoto, joueur));
                        System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueMoto.toString() + " "
                                + modeleMoto.toString() + " de couleur " + couleurMoto + " !");
                        System.out.println("-------------------------------------------");
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Non mais faut arrêter de tout stress test par pitié...");
                        System.out.println("-------------------------------------------");
                        break;
                }
            } catch (InputMismatchException | IndexOutOfBoundsException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerCreaVehicules.nextLine();
            }

        }
    }

    /**
     * Créé la voiture avec les infos voulues
     *
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerVoiture() {
        // On aurait pu faire une seule fonction, mais je (Morgan) voulait qu'il y ait des marques
        // Différentes selon l'engin. Bonus point si vous trouvez l'easter egg dans regarder le code
        System.out.println("Vous avez donc décidé de créer une voiture, félicitations !");
        System.out.println("Vous pouvez créer ces voitures : ");
        System.out.println("1. AUDI");
        System.out.println("2. FERRARI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        System.out.println("-------------------------------------------");
        switch (choixCreaVoiture) {
            case 1:
                return MarqueVehicules.AUDI;
            case 2:
                return MarqueVehicules.FERRARI;
            case 1985:
                return MarqueVehicules.DELOREAN;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    /**
     * Créé l'avion avec les infos voulues
     *
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerAvion() {
        System.out.println("Vous avez donc décidé de créer un avion, félicitations !");
        System.out.println("Vous pouvez créer ces avions : ");
        System.out.println("1. AIRBUS");
        System.out.println("2. GUIMBAL");
        System.out.println("3. SOCATA");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
            case 1:
                return MarqueVehicules.AIRBUS;
            case 2:
                return MarqueVehicules.GUIMBAL;
            case 3:
                return MarqueVehicules.SOCATA;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    /**
     * Créé le bateau avec les infos voulues
     *
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerBateau() {
        System.out.println("Vous avez donc décidé de créer un bateau, félicitations !");
        System.out.println("Vous pouvez créer ces bateaux : ");
        System.out.println("1. ACM");
        System.out.println("2. OCEA");
        System.out.println("3. PRESTIGE");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
            case 1:
                return MarqueVehicules.ACM;
            case 2:
                return MarqueVehicules.OCEA;
            case 3:
                return MarqueVehicules.PRESTIGE;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    /**
     * Créé le camion avec les infos voulues
     *
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerCamion() {
        System.out.println("Vous avez donc décidé de créer un camion, félicitations !");
        System.out.println("Vous pouvez créer ces camions : ");
        System.out.println("1. MAN");
        System.out.println("2. IVECO");
        System.out.println("3. SCANIA");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
            case 1:
                return MarqueVehicules.MAN;
            case 2:
                return MarqueVehicules.IVECO;
            case 3:
                return MarqueVehicules.SCANIA;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    /**
     * Créé la moto avec les infos voulues
     *
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerMoto() {
        System.out.println("Vous avez donc décidé de créer une moto, félicitations !");
        System.out.println("Vous pouvez créer ces motos : ");
        System.out.println("1. HARLEY");
        System.out.println("2. YAMAHA");
        System.out.println("3. DUCATI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
            case 1:
                return MarqueVehicules.HARLEY;
            case 2:
                return MarqueVehicules.YAMAHA;
            case 3:
                return MarqueVehicules.DUCATI;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    /**
     * Permet de choisir la couleur de sa voiture
     *
     * @return Renvoie un string qui correspong à la couleur
     */
    public static String choixCouleurVehicule() {
        System.out.println("Veuillez choisir votre couleur :");
        Scanner scannerCouleur = new Scanner(System.in);
        String choixCouleur = scannerCouleur.nextLine();
        System.out.println("Votre véhicule sera donc de couleur " + choixCouleur);
        System.out.println("-------------------------------------------");
        return choixCouleur;
    }

    /**
     * Permet de choisir un modèle pour notre véhicule. Comme il n'y a pas de modèle spécifique par véhicule osef
     *
     * @return renvoie le Modèle choisi
     */
    public static ModeleVehicules choixModele() {
        System.out.println("Vous devez maintenant choisir votre modèle, voici les choix : ");
        System.out.println("1. MTLCA");
        System.out.println("2. SLPKNT");
        System.out.println("3. IC9KLS");
        System.out.println("4. IRNMADN");
        System.out.println("5. OPTH");
        System.out.println("6. LECTRCCLLBY");
        System.out.println("7. BBMTL");
        System.out.println("8. DRMTHTR");
        System.out.print("Quel modèle voulez-vous ? ");
        Scanner scannerChoixModele = new Scanner(System.in);
        int choixModele = scannerChoixModele.nextInt();
        System.out.println("-------------------------------------------");

        switch (choixModele) {
            case 1:
                return ModeleVehicules.MTLCA;
            case 2:
                return ModeleVehicules.SLPKNT;
            case 3:
                return ModeleVehicules.IC9KLS;
            case 4:
                return ModeleVehicules.IRNMADN;
            case 5:
                return ModeleVehicules.OPTH;
            case 6:
                return ModeleVehicules.LECTRCCLLBY;
            case 7:
                return ModeleVehicules.BBMTL;
            case 8:
                return ModeleVehicules.DRMTHTR;
            case 1985:
                return ModeleVehicules.BTTF1985;
            default:
                System.out.println("Vu que vous voulez tout stress test on va s'amuser hein :)");
                return ModeleVehicules.TITANIC;
        }
    }

    // ----------------------- CREATION PERSONNAGE + ENVIRONMENT ----------------------------------

    /**
     * Cette méthode crée un environnement pour le personnage en lui attribuant plusieurs véhicules différents.
     * Elle crée une voiture, un bateau, un avion et une moto, puis les ajoute à la liste des véhicules du personnage.
     *
     * @param personnage Le personnage auquel les véhicules seront associés. Ce paramètre représente l'utilisateur du jeu
     *                   auquel ces objets sont attribués.
     */
    public static void createEnvironment(Personnage personnage) {
        Voiture voiture = new Voiture(MarqueVehicules.AUDI, ModeleVehicules.OPTH, "red", personnage);
        Bateau bateau = new Bateau(MarqueVehicules.ACM, ModeleVehicules.TITANIC, "blanc", personnage);
        Avion avion = new Avion(MarqueVehicules.AIRBUS, ModeleVehicules.IRNMADN, "blanc", personnage);
        Moto moto = new Moto(MarqueVehicules.HARLEY, ModeleVehicules.DRMTHTR, "noir", personnage);

        personnage.getVehicules().add(voiture);
        personnage.getVehicules().add(bateau);
        personnage.getVehicules().add(avion);
        personnage.getVehicules().add(moto);
    }

    /**
     * Une méthode qui en regroupe plusieurs pour créer le personnage
     *
     * @return Renvoie le personnage créé
     */
    public static Personnage creerPersonnage() {
        String pseudoJoueur = prendrePseudo();
        int longueurCheveuxJoueur = tailleCheveux();
        int tailleJoueur = tailleJoueur();
        String genreJoueur = genreJoueur();
        return new Personnage(pseudoJoueur, longueurCheveuxJoueur, tailleJoueur, genreJoueur);
    }

    /**
     * Fonction pour déterminer quels vêtements notre personnage va porter
     *
     * @param joueur Le personnage sur lequel on va mettre nos vêtements
     */
    public static void habillerPersonnage(Personnage joueur) {
        Scanner scannerVetements = new Scanner(System.in);
        System.out.println("Vous devez maintenant vous habiller !");
        System.out.println("Nous allons d'abord déterminer votre taille de vêtements !");
        // On récupère la taille des vêtements pour l'envoyer aux autres fonctions plus tard
        TailleVetement tailleVetement = choixTailleVetement();
        while (true) {
            try {
                System.out.println("Voulez-vous :");
                System.out.println("1. Créer vos vêtements");
                System.out.println("2. Choisir un outfit défini");
                System.out.print("Votre choix : ");
                int choixHabillage = scannerVetements.nextInt();
                switch (choixHabillage) {
                    case 1:
                        System.out.println("Vous avez choisi -> Créer vos vêtements");
                        System.out.println("-------------------------------------------");
                        choixHabits(tailleVetement, joueur);
                        break;
                    case 2:
                        System.out.println("Vous avez choisi -> Choisir un outfit défini");
                        System.out.println("-------------------------------------------");
                        outfitsSlayyy(tailleVetement, joueur);
                        break;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Veuillez choisir un bon numéro SVP !");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerVetements.nextLine();
            }
        }
    }

    /**
     * Fonction qui donne nos outfits définis
     *
     * @param tailleVetement La taille récupérée plus haut
     * @param joueur         Toujours le même joueur
     */
    public static void outfitsSlayyy(TailleVetement tailleVetement, Personnage joueur) {
        System.out.println("Vous avez choisi des outfits définis, slayyyy queen");
        Scanner scannerOutfit = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Vous avez le choix entre :");
                System.out.println("1. Outfit classique");
                System.out.println("2. Outfit décontracté");
                System.out.println("3. Outfit Festif");
                System.out.print("Votre choix : ");
                int choixOutfit = scannerOutfit.nextInt();
                switch (choixOutfit) {
                    case 1:
                        Vetement tshirtSobre = new Vetement(TypeVetement.T_SHIRT, "noir", tailleVetement);
                        Vetement jeanSobre = new Vetement(TypeVetement.JEAN, "noir", tailleVetement);
                        Vetement chaussuresSobre = new Vetement(TypeVetement.CHAUSSURE, "noir", tailleVetement);
                        joueur.vetements.add(tshirtSobre);
                        joueur.vetements.add(jeanSobre);
                        joueur.vetements.add(chaussuresSobre);
                        System.out.println("Vous avez choisi -> Outfit classique");
                        System.out.println("Vous portez maintenant un outfit classique, go au bureau Michel");
                        System.out.println("-------------------------------------------");
                        createEnvironment(joueur);
                        menuJoueur(joueur);
                        break;
                    case 2:
                        Vetement tshirtDecontracte = new Vetement(TypeVetement.T_SHIRT, "bleu", tailleVetement);
                        Vetement shortDecontracte = new Vetement(TypeVetement.SHORT, "bleu", tailleVetement);
                        Vetement tongs = new Vetement(TypeVetement.CHAUSSURE, "bleu", tailleVetement);
                        joueur.vetements.add(tshirtDecontracte);
                        joueur.vetements.add(shortDecontracte);
                        joueur.vetements.add(tongs);
                        System.out.println("Vous avez choisi -> Outfit décontracté");
                        System.out.println("On préfère le surf au bureau ? Felt my man, felt.");
                        System.out.println("-------------------------------------------");
                        createEnvironment(joueur);
                        menuJoueur(joueur);
                        break;
                    case 3:
                        Vetement pullNoel = new Vetement(TypeVetement.PULL, "rouge", tailleVetement);
                        Vetement jeanNoel = new Vetement(TypeVetement.JEAN, "rouge", tailleVetement);
                        Vetement chaussuresNoel = new Vetement(TypeVetement.CHAUSSURE, "rouge", tailleVetement);
                        joueur.vetements.add(pullNoel);
                        joueur.vetements.add(jeanNoel);
                        joueur.vetements.add(chaussuresNoel);
                        System.out.println("Vous avez choisi -> Outfit Festif");
                        // Hashtag talaref
                        System.out.println("Now, I have a machine gun, ho ho ho");
                        System.out.println("-------------------------------------------");
                        createEnvironment(joueur);
                        menuJoueur(joueur);
                        break;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Vous devez choisir un outfit. Svp. C'est mon travail.....");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerOutfit.nextLine();
            }
        }

    }

    /**
     * Notre fonction qui permet de créer notre propre style
     *
     * @param tailleVetement Toujours la même taille
     * @param joueur         En fait là c'est Billy on a changé de joueur (non)
     */
    public static void choixHabits(TailleVetement tailleVetement, Personnage joueur) {
        int compteVetements = 0;
        Scanner scannerFringues = new Scanner(System.in);
        Vetement tshirt = new Vetement(null, null, null);
        Vetement pull = new Vetement(null, null, null);
        Vetement jean = new Vetement(null, null, null);
        Vetement shorts = new Vetement(null, null, null);
        Vetement chaussures = new Vetement(null, null, null);
        while (compteVetements < 3) {
            try {
                System.out.println("Vous pouvez porter 3 vêtements maximum, vous en avez déjà " + compteVetements);
                System.out.println("Quel type de vetement voulez-vous mettre ?");
                System.out.println("Voici les vêtements disponibles :");
                System.out.println("1. T-Shirt");
                System.out.println("2. Pull");
                System.out.println("3. Jean");
                System.out.println("4. Short");
                System.out.println("5. Chaussures");
                System.out.println("6. Back");
                System.out.print("Votre choix : ");
                int choixFringues = scannerFringues.nextInt();
                switch (choixFringues) {
                    case 1:
                        // A chaque cas on vérifie si l'élément ou un similaire est déjà dans la liste
                        if (joueur.vetements.contains(tshirt)) {
                            System.out.println("Vous portez déjà un t-shirt");
                            break;
                        } else {
                            tshirt = creationVetement(TypeVetement.T_SHIRT, tailleVetement);
                            joueur.vetements.add(tshirt);
                            compteVetements++;
                            break;
                        }
                    case 2:
                        if (joueur.vetements.contains(pull)) {
                            System.out.println("Vous portez déjà un pull");
                            break;
                        } else {
                            pull = creationVetement(TypeVetement.PULL, tailleVetement);
                            joueur.vetements.add(pull);
                            compteVetements++;
                            break;
                        }
                    case 3:
                        // Particularité ici, jean et short sont 2 pantalons donc on les vérifie en même temps
                        if (joueur.vetements.contains(jean) || joueur.vetements.contains(shorts)) {
                            System.out.println("Vous portez déjà un pantalon");
                            break;
                        } else {
                            jean = creationVetement(TypeVetement.JEAN, tailleVetement);
                            joueur.vetements.add(jean);
                            compteVetements++;
                            break;
                        }
                    case 4:
                        if (joueur.vetements.contains(jean) || joueur.vetements.contains(shorts)) {
                            System.out.println("Vous portez déjà un pantalon");
                            break;
                        } else {
                            shorts = creationVetement(TypeVetement.SHORT, tailleVetement);
                            joueur.vetements.add(shorts);
                            compteVetements++;
                            break;
                        }
                    case 5:
                        if (joueur.vetements.contains(chaussures)) {
                            System.out.println("Vous portez déjà des chaussures");
                            break;
                        } else {
                            chaussures = creationVetement(TypeVetement.CHAUSSURE, tailleVetement);
                            joueur.vetements.add(chaussures);
                            compteVetements++;
                            break;
                        }
                    case 6:
                        System.out.println("Très bien, au revoir :)");
                        System.out.println("-------------------------------------------");
                        compteVetements = 3;
                        break;
                    default:
                        System.out.println("Il faut choisir une bonne option SVP !");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerFringues.nextLine();
            }
        }
    }

    /**
     * Fonction qui récupère la couleur du vêtement désiré
     *
     * @param type           Le type de vêtement
     * @param tailleVetement La taille (le retour de la vengeance)
     * @return Retourne le vêtement créé avec toutes les bonnes infos dedans
     */
    public static Vetement creationVetement(TypeVetement type, TailleVetement tailleVetement) {
        Scanner scannerCouleur = new Scanner(System.in);
        System.out.println("Quelle couleur doit avoir ce vêtement ?");
        String choixCouleur = scannerCouleur.nextLine();
        return new Vetement(type, choixCouleur, tailleVetement);
    }

    /**
     * Fonction qui nous permet de chopper quelle taille utiliser sur tous les vêtements
     *
     * @return Retourne la taille choisie par l'utilisateur
     */
    public static TailleVetement choixTailleVetement() {
        boolean choixValide = false;
        Scanner scannerTaille = new Scanner(System.in);
        System.out.println("Voici les tailles disponibles :");
        System.out.println("1. S");
        System.out.println("2. M");
        System.out.println("3. L");
        System.out.println("4. XL");
        System.out.println("5. XXL");
        System.out.println("6. XXXL");
        while (!choixValide) {
            try {
                System.out.print("\nVotre choix : ");
                int choixTaille = scannerTaille.nextInt();
                switch (choixTaille) {
                    case 1:
                        System.out.println("Vous avez choisi -> S");
                        System.out.println("-------------------------------------------");
                        return TailleVetement.S;
                    case 2:
                        System.out.println("Vous avez choisi -> M");
                        System.out.println("-------------------------------------------");
                        return TailleVetement.M;
                    case 3:
                        System.out.println("Vous avez choisi -> L");
                        System.out.println("-------------------------------------------");
                        return TailleVetement.L;
                    case 4:
                        System.out.println("Vous avez choisi -> XL");
                        System.out.println("-------------------------------------------");
                        return TailleVetement.XL;
                    case 5:
                        System.out.println("Vous avez choisi -> XXL");
                        System.out.println("-------------------------------------------");
                        return TailleVetement.XXL;
                    case 6:
                        System.out.println("Vous avez choisi -> XXXL");
                        System.out.println("-------------------------------------------");
                        return TailleVetement.XXXL;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Veuillez choisir une taille correcte");
                        System.out.println("-------------------------------------------");

                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerTaille.nextLine();
            }
        }
        return TailleVetement.L;
    }

    /**
     * Méthode qui récupère un pseudo pour notre joueur
     *
     * @return Retourne le nom entré par l'utilisateur
     */
    public static String prendrePseudo() {
        Scanner scannerNomJoueur = new Scanner(System.in);
        System.out.println("-------------------------------------------");
        System.out.println("\t\t\tCreate Character");
        System.out.println("-------------------------------------------");
        System.out.print("Veuillez entrer votre pseudo: ");
        return scannerNomJoueur.nextLine();
    }

    /**
     * Méthode pour récupérer une taille de cheveux
     *
     * @return Retourne une coupe longue, courte ou chauve
     */
    public static int tailleCheveux() {

        Scanner scannerCheveux = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("Voulez-vous des cheveux :");
                System.out.println("1. Courts");
                System.out.println("2. Longs");
                System.out.print("Votre choix: ");
                int longueurCheveux = scannerCheveux.nextInt();
                switch (longueurCheveux) {
                    case 1:
                        System.out.println("Vous avez choisi Cheveux Courts");
                        System.out.println("-------------------------------------------");
                        return 5;
                    case 2:
                        System.out.println("Vous avez choisi Cheveux Longs");
                        System.out.println("-------------------------------------------");
                        return 30;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Il faut choisir une bonne option SVP !");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerCheveux.nextLine();
            }
        }
    }

    /**
     * Méthode pour récupérer la taille du joueur
     *
     * @return Retourne une taille de 1.55m, 1.80m ou moins
     */
    public static int tailleJoueur() {
        Scanner scannerTaille = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("Êtes-vous plutôt :");
                System.out.println("1. Petit");
                System.out.println("2. Grand");
                System.out.print("Votre choix: ");
                int tailleJoueur = scannerTaille.nextInt();
                switch (tailleJoueur) {
                    case 1:
                        System.out.println("Vous avez choisi l'option Petit");
                        System.out.println("-------------------------------------------");
                        return 155;
                    case 2:
                        System.out.println("Vous avez choisi l'option Grand");
                        System.out.println("-------------------------------------------");
                        return 180;
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("Il faut choisir une bonne option SVP !");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerTaille.nextLine();
            }
        }
    }

    /**
     * Méthode pour déterminer le genre du joueur
     *
     * @return Retourne le genre choisi
     */
    public static String genreJoueur() {
        Scanner scannerGenre = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("Voulez-vous être :");
                System.out.println("1. Un Homme");
                System.out.println("2. Une Femme");
                System.out.print("Votre choix: ");
                int genreJoueur = scannerGenre.nextInt();
                switch (genreJoueur) {
                    case 1:
                        System.out.println("Vous avez choisi Homme");
                        System.out.println("-------------------------------------------");
                        return "Homme";
                    case 2:
                        System.out.println("Vous avez choisi Femme");
                        System.out.println("-------------------------------------------");
                        return "Femme";
                    default:
                        System.out.println("-------------------------------------------");
                        System.out.println("À bats la binarité woop woop");
                        System.out.println("-------------------------------------------");
                }
            } catch (InputMismatchException e) {
                System.out.println("-------------------------------------------");
                System.out.println("Entrée invalide! Veuillez entrer un numéro.");
                System.out.println("-------------------------------------------");
                scannerGenre.nextLine();
            }
        }
    }
}
