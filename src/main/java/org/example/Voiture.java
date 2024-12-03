package org.example;

public class Voiture extends Vehicules{

    /**
     * Constructeur de notre voiture
     * @param marque La Marque à choisir dans une énum
     * @param modele Le Modèle à choisir dans une énum
     * @param couleur La couleur
     * @param proprietaire Le propriétaire
     */
    public Voiture(MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire){
        super(marque, modele, couleur, proprietaire);
    }

    /**
     * Méthode uniquement pour tuer le moteur si la voiture tomber à l'eau
     */
    public void tomberEau(){
        this.moteur.setPointDegats(0);
    }

    /**
     * Méthode pour conduire une voiture, qui appelle la super-classe si le moteur n'est pas noyé.
     * @param joueur Quel joueur conduit la voiture (important)
     */
    public void conduire(Personnage joueur){
        if(this.moteur.getPointDegats() <= 0) {
            System.out.println("Vous ne pouvez pas conduire ce véhicule car le moteur est noyé womp womp");
        }
        else {
            super.conduire(joueur);
        }
    }



}
