package org.example;

import java.lang.reflect.Type;

public class Vetement {
    private TypeVetement type;
    private String couleur;
    private TailleVetement taille;

    public Vetement(TypeVetement type, String couleur, TailleVetement taille) {
        this.type = type;
        this.couleur = couleur;
        this.taille = taille;
    }

    public TypeVetement getType() {
        return type;
    }

    public void setType(TypeVetement type) {
        this.type = type;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public TailleVetement getTaille() {
        return taille;
    }

    public void setTaille(TailleVetement taille) {
        this.taille = taille;
    }
}
