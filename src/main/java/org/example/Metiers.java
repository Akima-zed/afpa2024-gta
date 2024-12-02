package org.example;

public interface Metiers {

    void listerCompetence();
    void listerCompetence(Personnage personnage);
    void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture);

    void facturerClient();
}
