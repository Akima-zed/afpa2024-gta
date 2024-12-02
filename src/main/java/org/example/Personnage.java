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
}
