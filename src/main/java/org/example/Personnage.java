package org.example;

import java.util.ArrayList;
import java.util.List;

public class Personnage {
    private String pseudo;
    private String sexe;
    private int taille;
    private int longueurCheveux;
    private List<Vetement> vetements = new ArrayList<>();
    private List<Vehicules> vehicules = new ArrayList<>();

    public Personnage(String pseudo, int longueurCheveux, int taille, String sexe) {
        this.pseudo = pseudo;
        this.longueurCheveux = longueurCheveux;
        this.taille = taille;
        this.sexe = sexe;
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
}
