package org.example;

public class Moteur {
    // Nombre de points de vie du moteur
    protected int pointDegats;

    /**
     * Constructeur Moteur
     * @param pointDegats Nombre de PVs du moteur
     */
    public Moteur(int pointDegats){
        this.pointDegats = pointDegats;
    }

    public int getPointDegats() {
        return pointDegats;
    }

    public void setPointDegats(int pointDegats) {
        this.pointDegats = pointDegats;
    }
}
