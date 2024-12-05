package org.example;


import java.util.InputMismatchException;
import java.util.Scanner;



public class Main {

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
                        createEnvironment(personnage);
                        menuJoueur(personnage);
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

    public static void createEnvironment(Personnage personnage) {
        personnage.getVehicules().add(new Voiture(MarqueVehicules.AUDI, ModeleVehicules.OPTH, "red", personnage));
        personnage.getVehicules().add(new Bateau(MarqueVehicules.ACM, ModeleVehicules.TITANIC, "blanc", personnage));
        personnage.getVehicules().add(new Avion(MarqueVehicules.AIRBUS, ModeleVehicules.IRNMADN, "blanc", personnage));
        personnage.getVehicules().add(new Moto(MarqueVehicules.HARLEY, ModeleVehicules.DRMTHTR, "noir", personnage));
    }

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
                System.out.println("Bienvenue dans le Menu du Joueur.\n" +
                        "Qu'est-ce que vous voulez faire:\n" +
                        "1. Menu Vehicules\n" +
                        "2. Aller chez Coiffeur\n" +
                        "3. Aller chez Garagiste\n" +
                        "4. Back");
                System.out.print("Votre choix: ");
                int choisir = scanner.nextInt();
                switch (choisir) {
                    case 1:
                        menuincroyablewow.menuVehicules(personnage);
                        break;
                    case 2:
                        coiffeur.listerCompetence(personnage);
                        break;
                    case 3:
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
     * Une méthode qui en regroupe plusieurs pour créer le personnage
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
     * FOnction pour déterminer quels vêtements notre personnage va porter
     * @param joueur Le personnage sur lequel on va mettre nos vêtements
     */
    public static void habillerPersonnage(Personnage joueur) {
        System.out.println("Vous devez maintenant vous habiller !");
        System.out.println("Nous allons d'abord déterminer votre taille de vêtements !");
        // On récupère la taille des vêtements pour l'envoyer aux autres fonctions plus tard
        TailleVetement tailleVetement = choixTailleVetement();
        try {
            System.out.println("\nVoulez-vous :");
            System.out.println("1. Créer vos vêtements");
            System.out.println("2. Choisir un outfit défini");
            Scanner scannerVetements = new Scanner(System.in);
            System.out.print("Votre choix : ");
            int choixHabillage = scannerVetements.nextInt();
            switch (choixHabillage) {
                case 1:
                    choixHabits(tailleVetement, joueur);
                    break;
                case 2:
                    outfitsSlayyy(tailleVetement, joueur);
                    break;
                default:
                    System.out.println("Veuillez choisir un bon numéro SVP !");
            }
        } catch (InputMismatchException e) {
            System.out.println("-------------------------------------------");
            System.out.println("Entrée invalide! Veuillez entrer un numéro.");
            System.out.println("-------------------------------------------");
        }
    }

    /**
     * Fonction qui donne nos outfits définis
     * @param tailleVetement La taille récupérée plus haut
     * @param joueur Toujours le même joueur
     */
    public static void outfitsSlayyy(TailleVetement tailleVetement, Personnage joueur){
        System.out.println("Vous avez choisi des outfits définis, slayyyy queen");

        try {
            System.out.println("Vous avez le choix entre :");
            System.out.println("1. Outfit classique");
            System.out.println("2. Outfit décontracté");
            System.out.println("3. Outfit Festif");
            System.out.print("Votre choix : ");
            Scanner scannerOutfit = new Scanner(System.in);
            int choixOutfit = scannerOutfit.nextInt();
            switch (choixOutfit) {
                case 1:
                    Vetement tshirtSobre = new Vetement(TypeVetement.T_SHIRT, "noir", tailleVetement);
                    Vetement jeanSobre = new Vetement(TypeVetement.JEAN, "noir", tailleVetement);
                    Vetement chaussuresSobre = new Vetement(TypeVetement.CHAUSSURE, "noir", tailleVetement);
                    joueur.vetements.add(tshirtSobre);
                    joueur.vetements.add(jeanSobre);
                    joueur.vetements.add(chaussuresSobre);
                    System.out.println("Vous portez maintenant un outfit classique, go au bureau Michel");
                    break;
                case 2:
                    Vetement tshirtDecontracte = new Vetement(TypeVetement.T_SHIRT, "bleu", tailleVetement);
                    Vetement shortDecontracte = new Vetement(TypeVetement.SHORT, "bleu", tailleVetement);
                    Vetement tongs = new Vetement(TypeVetement.CHAUSSURE, "bleu", tailleVetement);
                    joueur.vetements.add(tshirtDecontracte);
                    joueur.vetements.add(shortDecontracte);
                    joueur.vetements.add(tongs);
                    System.out.println("On préfère le surf au bureau ? Felt my man, felt.");
                    break;
                case 3:
                    Vetement pullNoel = new Vetement(TypeVetement.PULL, "rouge", tailleVetement);
                    Vetement jeanNoel = new Vetement(TypeVetement.JEAN, "rouge", tailleVetement);
                    Vetement chaussuresNoel = new Vetement(TypeVetement.CHAUSSURE, "rouge", tailleVetement);
                    joueur.vetements.add(pullNoel);
                    joueur.vetements.add(jeanNoel);
                    joueur.vetements.add(chaussuresNoel);
                    // Hashtag talaref
                    System.out.println("Now, I have a machine gun, ho ho ho");
                    break;
                default:
                    System.out.println("Vous devez choisir un outfit. Svp. C'est mon travail.....");
            }
        } catch (InputMismatchException e) {
            System.out.println("-------------------------------------------");
            System.out.println("Entrée invalide! Veuillez entrer un numéro.");
            System.out.println("-------------------------------------------");
        }
    }

    /**
     * Notre fonction qui permet de créer notre propre style
     * @param tailleVetement Toujours la même taille
     * @param joueur En fait là c'est Billy on a changé de joueur (non)
     */
    public static void choixHabits(TailleVetement tailleVetement, Personnage joueur){
        int compteVetements = 0;
        Scanner scannerFringues = new Scanner(System.in);
        Vetement tshirt = new Vetement(null, null, null);
        Vetement pull = new Vetement(null, null, null);
        Vetement jean = new Vetement(null, null, null);
        Vetement shorts = new Vetement(null, null, null);
        Vetement chaussures = new Vetement(null, null, null);
        while (compteVetements < 3) {
            try {
                System.out.println("Vous pouvez porter 3 vêtements maximum, vous en avez déjà "+compteVetements);
                System.out.println("Quel type de vetement voulez-vous mettre ?");
                System.out.println("Voici les vêtements disponibles :");
                System.out.println("1. T-Shirt");
                System.out.println("2. Pull");
                System.out.println("3. Jean");
                System.out.println("4. Short");
                System.out.println("5. Chaussures");
                System.out.println("6. Quitter");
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
                        compteVetements = 3;
                        break;
                    default:
                        System.out.println("Il faut choisir une bonne option SVP !");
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
     * @param type Le type de vêtement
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
                        return TailleVetement.S;
                    case 2:
                        return TailleVetement.M;
                    case 3:
                        return TailleVetement.L;
                    case 4:
                        return TailleVetement.XL;
                    case 5:
                        return TailleVetement.XXL;
                    case 6:
                        return TailleVetement.XXXL;
                    default:
                        System.out.println("Veuillez choisir une taille correcte");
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
            }
        }
    }

    public static void main(String[] args) {

        menuPrincipal();


    }
}