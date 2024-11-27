package org.example;

public interface Metiers {

    void listerCompetence();
    void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture);

    void facturerClient();
}
