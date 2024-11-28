package org.example;

public class Garagiste extends Personnage implements Metiers {


    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);
    }

    @Override
    public void listerCompetence() {

    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {

    }

    @Override
    public void facturerClient() {

    }
}
