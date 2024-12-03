package org.example;

import java.util.Scanner;

public class menuincroyablewow {

    public void menuVehicules(Personnage joueur){
        System.out.println("Bienvenue dans notre menu des véhicules !");
        System.out.println("Que voulez-vous faire aujourd'hui ?");
        System.out.println("1 : \tVoir la liste des véhicules disponibles pour vous");
        System.out.print("2 : \tCréer un nouveau véhicule");
        Scanner scannerVehicules = new Scanner(System.in);
        int choixScanner = scannerVehicules.nextInt();
        switch(choixScanner){
            case 1:
                afficherVehicules(joueur);
                break;
            case 2:
                creerVehicule(joueur);
                break;
            default:
                System.out.println("Veuillez choisir un nombre valide svp !");
                break;
        }
    }

    public void afficherVehicules(Personnage joueur){
        System.out.println("Liste des véhicules disponibles pour "+joueur.getPseudo()+" : ");
        if(joueur.get)
    }
}
