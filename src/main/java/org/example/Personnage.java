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

    public void habillerPersonnage(){
        Vetement tshirt = new Vetement(TypeVetement.T_SHIRT, "bleu", TailleVetement.L);
        Vetement pantalon = new Vetement(TypeVetement.JEAN, "noir", TailleVetement.M);
        Vetement chaussures = new Vetement(TypeVetement.CHAUSSURE, "noir", TailleVetement.L);
        this.vetements.add(tshirt);
        this.vetements.add(pantalon);
        this.vetements.add(chaussures);
    }

    public static String prendrePseudo(){
        Scanner scannerNomJoueur = new Scanner(System.in);
        System.out.println("Veuillez entrer votre pseudo !");
        return scannerNomJoueur.nextLine();
    }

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

    public void crediter(int somme){
        this.setArgent(this.getArgent()+somme);
    }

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

    public void attaquerPersonne(int degats, Personnage cible){
        cible.setPointsVie(cible.getPointsVie()-degats);
    }

    public void attaquerVehicule(int degats, Vehicules cible){
        cible.setPointsDegats(cible.getPointsDegats()-degats);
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
