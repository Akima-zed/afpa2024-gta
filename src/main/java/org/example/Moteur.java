package org.example;

public class Moteur {
    protected int pointDegats;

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
