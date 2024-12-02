package org.example;

public class Main {

    public static void main(String[] args) {

        Personnage joueur = new Personnage("XxXBenoitDu22xXx", 25, 155, "Homme");
        System.out.println("Coucou la Tchim");
        Voiture voiture = new Voiture(MarqueVehicules.DELOREAN, ModeleVehicules.BTTF1985, "grise", joueur);
    }
}