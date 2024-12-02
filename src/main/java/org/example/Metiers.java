package org.example;

public interface Metiers {

    void listerCompetence();
    int listerCompetence(Personnage personnage);
    void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture);

    void facturerClient();
}
