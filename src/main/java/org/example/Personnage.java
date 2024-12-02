package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Personnage {
    private String pseudo;
    private String sexe;
    private int taille;
    private int longueurCheveux;
    private int argent;
    private int degatsPhysiques;
    private int pointsVie;
    private List<Vetement> vetements = new ArrayList<>();
    private List<Vehicules> vehicules = new ArrayList<>();

    /**
     * Constructeur de nos personnages (joueurs et/ou PNJs)
     * @param pseudo Nom du personnage
     * @param longueurCheveux Longueur des cheveux
     * @param taille Taille du perso
     * @param sexe Son genre
     */
    public Personnage(String pseudo, int longueurCheveux, int taille, String sexe) {
        this.pseudo = pseudo;
        this.longueurCheveux = longueurCheveux;
        this.taille = taille;
        this.sexe = sexe;
        this.argent = 200;
        this.degatsPhysiques = 10;
        this.pointsVie = 150;
        habillerPersonnage();
    }

    //TODO POur permettre au joueur de choisir ses vetements

    public void habillerPersonnage(){
        int compteVetements = 0;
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

        }
    }

    //TODO Va créer le vetement et le renvoyer

//    public Vetement creationVetement(TypeVetement type){
//        return vetement;
//    }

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

    /**
     * Méthode pour payer quelque chose à quelqu'un
     * @param crediteur Le personnage qui va payer
     * @param cible Le personnage qui va être payé
     * @param somme La somme demandée
     * @return Retourne un booléen pour être utilisé chez les pros
     */
    public boolean payer(Personnage crediteur, Personnage cible, int somme){
        if(crediteur.getArgent()<somme){
            System.out.println("Tu peux pas payer, t'es à sec Michel !");
            return false;
        }
        else{
            crediteur.setArgent(crediteur.getArgent()-somme);
            cible.crediter(somme);
            return true;
        }
    }

    /**
     * Méthode qui crédite la personne
     * @param somme Arjon
     */
    public void crediter(int somme){
        this.setArgent(this.getArgent()+somme);
    }

    /**
     * Si les voitures ont des PVs...
     * @param degats Les dégâts infligés
     * @param cibleHumaine La cible si humaine
     * @param cibleVehiculaire La cible si c'est un Transformers
     */
    public void attaquer(int degats, Personnage cibleHumaine, Vehicules cibleVehiculaire){
        if(cibleHumaine == null && cibleVehiculaire == null){
            System.out.println("Frérot tu veux attaquer qui ? Seppuku ??????");
            System.out.println("Votre intelligence descend de 5 points");
        } else if (cibleHumaine == null) {
            this.attaquerVehicule(degats, cibleVehiculaire);
        }
        else {
            this.attaquerPersonne(degats, cibleHumaine);
        }
    }

    /**
     * Méthode si on attaque un humain
     * @param degats Les dégâts infligés
     * @param cible La cible qui va prendre une raclée
     */
    public void attaquerPersonne(int degats, Personnage cible){
        cible.setPointsVie(cible.getPointsVie()-degats);
    }

    /**
     * Méthode si on attaque Flash McQueen
     * @param degats Les dégâts infligés
     * @param cible Pauvre Flash...
     */
    public void attaquerVehicule(int degats, Vehicules cible){
        cible.prendreDegats(degats);
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    public int getLongueurCheveux() {
        return longueurCheveux;
    }

    public void setLongueurCheveux(int longueurCheveux) {
        this.longueurCheveux = longueurCheveux;
    }

    public int getArgent() {
        return argent;
    }

    public void setArgent(int argent) {
        this.argent = argent;
    }

    public int getDegatsPhysiques() {
        return degatsPhysiques;
    }

    public void setDegatsPhysiques(int degatsPhysiques) {
        this.degatsPhysiques = degatsPhysiques;
    }

    public int getPointsVie() {
        return pointsVie;
    }

    public void setPointsVie(int pointsVie) {
        this.pointsVie = pointsVie;
    }
}
