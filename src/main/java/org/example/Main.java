package org.example;

import java.util.Scanner;

public class Main {

    public static Personnage creerPersonnage(){
        String pseudoJoueur = prendrePseudo();
        int longueurCheveuxJoueur = tailleCheveux();
        int tailleJoueur = tailleJoueur();
        String genreJoueur = genreJoueur();
        return new Personnage(pseudoJoueur, longueurCheveuxJoueur, tailleJoueur, genreJoueur);
    }

    public static void habillerPersonnage(Personnage joueur){
        // On initialise un compteur de vêtements créés
        int compteVetements = 0;
        // ON initialise des vêtements "null" pour pouvoir les vérifier plus bas
        Vetement tshirt = new Vetement(null,null,null);
        Vetement pull = new Vetement(null, null,null);
        Vetement jean = new Vetement(null,null,null);
        Vetement shorts = new Vetement(null, null,null);
        Vetement chaussures = new Vetement(null,null,null);
        System.out.println("Vous devez maintenant vous habiller !");
        while(compteVetements<3){
            System.out.println("Quel type de vetement voulez-vous mettre ?");
            Scanner scannerFringues = new Scanner(System.in);
            System.out.println("Voici les vêtements disponibles :");
            System.out.println("1 : \tT-Shirt");
            System.out.println("2 : \tPull");
            System.out.println("3 : \tJean");
            System.out.println("4 : \tShort");
            System.out.println("5 : \tChaussures");
            System.out.println("6 : \tOn s'arrête ici");
            System.out.println("\nVotre choix : ");
            int choixFringues = scannerFringues.nextInt();
            switch (choixFringues){
                case 1:
                    if(joueur.vetements.contains(tshirt)){
                        System.out.println("Vous portez déjà un t-shirt");
                        break;
                    }
                    else {
                        tshirt = creationVetement(TypeVetement.T_SHIRT);
                        joueur.vetements.add(tshirt);
                        compteVetements++;
                        break;}
                case 2:
                    if(joueur.vetements.contains(pull)){
                        System.out.println("Vous portez déjà un pull");
                        break;
                    }
                    else{
                        pull = creationVetement(TypeVetement.PULL);
                        joueur.vetements.add(pull);
                        compteVetements++;
                        break;
                    }
                case 3:
                    if(joueur.vetements.contains(jean) || joueur.vetements.contains(shorts)){
                        System.out.println("Vous portez déjà un pantalon");
                        break;
                    }
                    else {
                        jean = creationVetement(TypeVetement.JEAN);
                        joueur.vetements.add(jean);
                        compteVetements++;
                        break;
                    }
                case 4:
                    if(joueur.vetements.contains(jean) || joueur.vetements.contains(shorts)){
                        System.out.println("Vous portez déjà un pantalon");
                        break;
                    }
                    else{
                        shorts = creationVetement(TypeVetement.SHORT);
                        joueur.vetements.add(shorts);
                        compteVetements++;
                        break;
                    }
                case 5:
                    if(joueur.vetements.contains(chaussures)){
                        System.out.println("Vous portez déjà des chaussures");
                        break;
                    }
                    else{
                        chaussures = creationVetement(TypeVetement.CHAUSSURE);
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
        }
    }


    public static Vetement creationVetement(TypeVetement type){
        Scanner scannerCouleur = new Scanner(System.in);
        System.out.println("Quelle couleur doit avoir ce vêtement ?");
        String choixCouleur = scannerCouleur.nextLine();
        TailleVetement tailleVetement = choixTailleVetement();
        return new Vetement(type, choixCouleur, tailleVetement);
    }

    public static TailleVetement choixTailleVetement(){
        boolean choixValide = false;
        Scanner scannerTaille = new Scanner(System.in);
        System.out.println("Voici les tailles disponibles :");
        System.out.println("1 : \tS");
        System.out.println("2 : \tM");
        System.out.println("3 : \tL");
        System.out.println("4 : \tXL");
        System.out.println("5 : \tXXL");
        System.out.println("6 : \tXXXL");
        while(!choixValide) {
            System.out.println("\nVotre choix : ");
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
        }
        return TailleVetement.XXXL;
    }

    /**
     * Méthode qui récupère un pseudo pour notre joueur
     * @return Retourne le nom entré par l'utilisateur
     */
    public static String prendrePseudo(){
        Scanner scannerNomJoueur = new Scanner(System.in);
        System.out.println("Veuillez entrer votre pseudo !");
        return scannerNomJoueur.nextLine();
    }

    /**
     * Méthode pour récupérer une taille de cheveux
     * @return Retourne une coupe longue, courte ou chauve
     */
    public static int tailleCheveux(){
        System.out.println("Voulez-vous des cheveux :");
        System.out.println("1 : \tCourts");
        System.out.println("2 : \tLongs");
        Scanner scannerCheveux = new Scanner(System.in);
        int longueurCheveux = scannerCheveux.nextInt();
        switch (longueurCheveux) {
            case 1:
                System.out.println("Vous avez choisi Cheveux Courts");
                return 5;
            case 2:
                System.out.println("Vous avez choisi Cheveux Longs");
                return 30;
            default:
                System.out.println("Eh ba tu seras chauve gg\n");
        }
        return 0;
    }

    /**
     * Méthode pour récupérer la taille du joueur
     * @return Retourne une taille de 1.55m, 1.80m ou moins
     */
    public static int tailleJoueur(){
        System.out.println("Êtes-vous plutôt :");
        System.out.println("1 : \tPetit");
        System.out.println("2 : \tGrand");

        Scanner scannerTaille = new Scanner(System.in);
        int tailleJoueur = scannerTaille.nextInt();
        switch (tailleJoueur) {
            case 1:
                return 155;
            case 2:
                return 180;
            default:
                System.out.println("Tu veux donc pas choisir, tant mieux\n");
        }
        return 69;
    }

    /**
     * Méthode pour déterminer le genre du joueur
     * @return Retourne le genre choisi
     */
    public static String genreJoueur(){
        System.out.println("Voulez-vous être :");
        System.out.println("1 : \tUn Homme");
        System.out.println("2 : \tUne Femme");
        Scanner scannerGenre = new Scanner(System.in);
        int genreJoueur = scannerGenre.nextInt();
        switch (genreJoueur) {
            case 1:
                return "Homme";
            case 2:
                return "Femme";
            default:
                System.out.println("À bats la binarité woop woop\n");
        }
        return "Non-Binaire";
    }

    public static void main(String[] args) {

        System.out.println("Bienvenue sur notre SUPER GTA WOW :emoji rigolo ici: \n");
        Personnage joueur = creerPersonnage();
        habillerPersonnage(joueur);
        joueur.afficherPersonnage();
        Personnage conducteur = new Personnage("Jim", 0,0,"homme");
        Voiture voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "grise", conducteur);
        voiture.conduire(conducteur);
        voiture.conduire(joueur);
    }
}