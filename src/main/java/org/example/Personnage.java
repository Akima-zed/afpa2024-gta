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

    public Personnage(String pseudo, int longueurCheveux, int taille, String sexe) {
        this.pseudo = pseudo;
        this.longueurCheveux = longueurCheveux;
        this.taille = taille;
        this.sexe = sexe;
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
