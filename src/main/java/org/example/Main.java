package org.example;

public class Main {

    public static void main(String[] args) {

        System.out.println("Bienvenue sur notre SUPER GTA WOW :emoji rigolo ici: \n");
        String pseudoJoueur = Personnage.prendrePseudo();
        int longueurCheveuxJoueur = Personnage.tailleCheveux();
        int tailleJoueur = Personnage.tailleJoueur();
        String genreJoueur = Personnage.genreJoueur();
        Personnage conducteur = new Personnage("Jim", 0,0,"homme");
        Garagiste garagiste = new Garagiste("Billy", 0, 0, "Homme");
        Coiffeur coiffeur = new Coiffeur("Micheline",0,0,"Femme");
        Personnage joueur = new Personnage(pseudoJoueur, longueurCheveuxJoueur, tailleJoueur, genreJoueur);
        Voiture voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "grise", conducteur);
        voiture.conduire(conducteur);
        voiture.conduire(joueur);
    }
}