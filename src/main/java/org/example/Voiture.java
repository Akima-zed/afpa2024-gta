package org.example;

public class Voiture extends Vehicules{

    public Voiture(MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire){
        super(marque, modele, couleur, proprietaire);
    }

    public void tomberEau(){
        this.moteur.setPointDegats(0);
    }

    public void conduire(Personnage joueur){
        if(this.moteur.getPointDegats() <= 0) {
            System.out.println("Vous ne pouvez pas conduire ce véhicule car le moteur est noyé womp womp");
        }
        else {
            super.conduire(joueur);
        }
    }



}
