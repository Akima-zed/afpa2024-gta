package org.example;

import java.util.ArrayList;
import java.util.List;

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

    public Personnage(String pseudo, int longueurCheveux, int taille, String sexe, int argent, int pointsVie) {
        this.pseudo = pseudo;
        this.longueurCheveux = longueurCheveux;
        this.taille = taille;
        this.sexe = sexe;
        this.argent = argent;
        this.degatsPhysiques = 10;
        this.pointsVie = pointsVie;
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

    public void payer(Personnage crediteur, Personnage cible, int somme){
        if(crediteur.getArgent()<somme){
            System.out.println("Tu peux pas payer, t'es à sec Michel !");
        }
        else{
            crediteur.setArgent(crediteur.getArgent()-somme);
            cible.crediter(somme);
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
