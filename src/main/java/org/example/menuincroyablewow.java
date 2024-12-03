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
        if(joueur.getVetements().isEmpty()){
            System.out.println("Vous n'avez aucun véhicule en votre possession.");
        }
        else{
            for(Vehicules vehicules : joueur.getVehicules()){
                System.out.println(vehicules);
            }
        }
        System.out.println("\nAppuyez sur Entrée pour retourner au menu !");
        Scanner scanner = new Scanner(System.in);
        String retourMenu = scanner.nextLine();
    }

    public void creerVehicule(Personnage joueur){
        System.out.println("Bienvenue dans notre menu de création de véhicules !");
        System.out.println("\nIci, vous pouvez créer :");
        System.out.println("1 : \tUne Voiture");
        System.out.println("2 : \tUn Avion");
        System.out.println("3 : \tUn Bateau");
        System.out.println("4 : \tUn Camion");
        System.out.println("5 : \tUne Moto");
        System.out.println("6 : \tQuitter");
        Scanner scannerCreaVehicules = new Scanner(System.in);
        System.out.print("\nQue choisissez-vous ?");
        int choixCreaVehicules = scannerCreaVehicules.nextInt();
        switch(choixCreaVehicules){
            case 1:
                creerVoiture(joueur);
                break;
            case 2:
                creerAvion(joueur);
                break;
            case 3:
                creerBateau(joueur);
                break;
            case 4:
                creerCamion(joueur);
                break;
            case 5:
                creerMoto(joueur);
                break;
            case 6:
                quitter jsp comment vous voulez faire ça;
                break;
            default:
                System.out.println("Non mais faut arrêter de tout stress test par pitié...");
        }
    }

    public void creerVoiture(Personnage joueur){
        System.out.println("Vous avez donc décidé de créer une voiture, félicitations !");
        System.out.println("Vous pouvez créer ces voitures : ");
        System.out.println("1 : \tAUDI");
        System.out.println("2 : \tFERRARI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch(choixCreaVoiture){
            case 1:
                choixModele(MarqueVehicules.AUDI, joueur);
                break;
            case 2:
                choixModele(MarqueVehicules.FERRARI, joueur);
                break;
            case 1985:
                choixModele(MarqueVehicules.DELOREAN, joueur);
                break;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
        }
    }

    public void choixModele(MarqueVehicules marque, Personnage joueur){

    }

}
