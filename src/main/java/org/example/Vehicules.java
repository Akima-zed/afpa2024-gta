package org.example;

public abstract class Vehicules {

    protected String marque;
    protected String modele;
    protected String couleur;
    protected int pointsDegats;
    protected Moteur moteur;
    protected Personnage proprietaire;


    public Vehicules(MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire){
        this.marque = marque.toString();
        this.modele = modele.toString();
        this.couleur = couleur;
        this.pointsDegats = 100;
        this.moteur = new Moteur(100);
        this.proprietaire = proprietaire;
    }

    public void conduire(Personnage joueur) {
        if (this.getPointsDegats() <= 0) {
            System.out.println("Impossible de conduire, ce véhite est kaput");
        } else {
            System.out.println(joueur + "fait vroum vroum sur son véhicule heheCat");
        }
    }

    public Personnage getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Personnage proprietaire) {
        this.proprietaire = proprietaire;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public int getPointsDegats() {
        return pointsDegats;
    }

    public void setPointsDegats(int pointsDegats) {
        this.pointsDegats = pointsDegats;
    }
}
