package org.example;

import java.util.Scanner;

public class menuincroyablewow {

    public static void menuVehicules(Personnage joueur){
        while (true)
        {
            System.out.println("Bienvenue dans notre menu des véhicules !");
            System.out.println("Que voulez-vous faire aujourd'hui ?");
            System.out.println("1 : \tVoir la liste des véhicules disponibles pour vous");
            System.out.println("2 : \tCréer un nouveau véhicule");
            System.out.print("3 : \tQuitter");
            Scanner scannerVehicules = new Scanner(System.in);
            int choixScanner = scannerVehicules.nextInt();

            switch(choixScanner) {
                case 1:
                    afficherVehicules(joueur);
                    break;
                case 2:
                    creerVehicule(joueur);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Veuillez choisir un nombre valide svp !");
                    break;
            }
        }
    }

    public static void afficherVehicules(Personnage joueur){
        System.out.println("Liste des véhicules disponibles pour "+joueur.getPseudo()+" : ");
        if(joueur.getVehicules().isEmpty()){
            System.out.println("Vous n'avez aucun véhicule en votre possession.");
        }
        else{
            for(Vehicules vehicules : joueur.getVehicules()){
                int i=1;
                System.out.print(i+" \t");
                vehicules.afficherInfosVehicule();
                System.out.println("\nAppuyez sur Entrée pour retourner au menu !");
                Scanner scanner = new Scanner(System.in);
                String retourMenu = scanner.nextLine();
                System.out.println("Souhaitez-vous :");
                System.out.println("1 - \tSélectionner un véhicule");
                System.out.println("2 - \tRetourner au menu principal");
                Scanner scannerChoixVoiture = new Scanner(System.in);
                int choixMenuVehicules = scannerChoixVoiture.nextInt();
                switch (choixMenuVehicules){
                    case 1:
                        menuVehiculesAvance();
                        break;
                    case 2:
                        return;
                }
            }
        }
    }

    public static void menuVehiculesAvance(){

    }



    public static void creerVehicule(Personnage joueur){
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
                MarqueVehicules marqueVoiture = creerVoiture();
                String couleurVoiture = choixCouleurVehicule();
                ModeleVehicules modeleVoiture = choixModele();
                joueur.getVehicules().add(new Voiture(marqueVoiture, modeleVoiture, couleurVoiture, joueur));
                System.out.println(joueur.getPseudo() +" possède maintenant une " + marqueVoiture.toString() + " "
                + modeleVoiture.toString() +" de couleur "+couleurVoiture+" !");
                break;
            case 2:
                MarqueVehicules marqueAvion = creerAvion();
                String couleurAvion = choixCouleurVehicule();
                ModeleVehicules modeleAvion = choixModele();
                joueur.getVehicules().add(new Avion(marqueAvion, modeleAvion, couleurAvion, joueur));
                System.out.println(joueur.getPseudo() +" possède maintenant une " + marqueAvion.toString() + " "
                        + modeleAvion.toString() +" de couleur "+couleurAvion+" !");
                break;
            case 3:
                MarqueVehicules marqueBateau = creerBateau();
                String couleurBateau = choixCouleurVehicule();
                ModeleVehicules modeleBateau = choixModele();
                joueur.getVehicules().add(new Bateau(marqueBateau, modeleBateau, couleurBateau, joueur));
                System.out.println(joueur.getPseudo() +" possède maintenant une " + marqueBateau.toString() + " "
                        + modeleBateau.toString() +" de couleur "+couleurBateau+" !");
                break;
            case 4:
                MarqueVehicules marqueCamion = creerCamion();
                String couleurCamion = choixCouleurVehicule();
                ModeleVehicules modeleCamion = choixModele();
                joueur.getVehicules().add(new Camion(marqueCamion, modeleCamion, couleurCamion, joueur));
                System.out.println(joueur.getPseudo() +" possède maintenant une " + marqueCamion.toString() + " "
                        + modeleCamion.toString() +" de couleur "+couleurCamion+" !");
                break;
            case 5:
                MarqueVehicules marqueMoto = creerMoto();
                String couleurMoto = choixCouleurVehicule();
                ModeleVehicules modeleMoto = choixModele();
                joueur.getVehicules().add(new Moto(marqueMoto, modeleMoto, couleurMoto, joueur));
                System.out.println(joueur.getPseudo() +" possède maintenant une " + marqueMoto.toString() + " "
                        + modeleMoto.toString() +" de couleur "+couleurMoto+" !");
                break;
            case 6:
//                quitter jsp comment vous voulez faire ça;
                break;
            default:
                System.out.println("Non mais faut arrêter de tout stress test par pitié...");
        }
    }

    public static MarqueVehicules creerVoiture(){
        System.out.println("Vous avez donc décidé de créer une voiture, félicitations !");
        System.out.println("Vous pouvez créer ces voitures : ");
        System.out.println("1 : \tAUDI");
        System.out.println("2 : \tFERRARI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch(choixCreaVoiture){
            case 1:
                return MarqueVehicules.AUDI;
            case 2:
                return MarqueVehicules.FERRARI;
            case 1985:
                return MarqueVehicules.DELOREAN;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    public static MarqueVehicules creerAvion(){
        System.out.println("Vous avez donc décidé de créer un avion, félicitations !");
        System.out.println("Vous pouvez créer ces avions : ");
        System.out.println("1 : \tAIRBUS");
        System.out.println("2 : \tGUIMBAL");
        System.out.println("3 : \tSOCATA");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch(choixCreaVoiture){
            case 1:
                return MarqueVehicules.AIRBUS;
            case 2:
                return MarqueVehicules.GUIMBAL;
            case 3:
                return MarqueVehicules.SOCATA;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    public static MarqueVehicules creerBateau(){
        System.out.println("Vous avez donc décidé de créer un bateau, félicitations !");
        System.out.println("Vous pouvez créer ces bateaux : ");
        System.out.println("1 : \tACM");
        System.out.println("2 : \tOCEA");
        System.out.println("3 : \tPRESTIGE");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch(choixCreaVoiture){
            case 1:
                return MarqueVehicules.ACM;
            case 2:
                return MarqueVehicules.OCEA;
            case 3:
                return MarqueVehicules.PRESTIGE;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    public static MarqueVehicules creerCamion(){
        System.out.println("Vous avez donc décidé de créer un camion, félicitations !");
        System.out.println("Vous pouvez créer ces camions : ");
        System.out.println("1 : \tMAN");
        System.out.println("2 : \tIVECO");
        System.out.println("3 : \tSCANIA");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch(choixCreaVoiture){
            case 1:
                return MarqueVehicules.MAN;
            case 2:
                return MarqueVehicules.IVECO;
            case 3:
                return MarqueVehicules.SCANIA;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    public static MarqueVehicules creerMoto(){
        System.out.println("Vous avez donc décidé de créer une moto, félicitations !");
        System.out.println("Vous pouvez créer ces motos : ");
        System.out.println("1 : \tHARLEY");
        System.out.println("2 : \tYAMAHA");
        System.out.println("3 : \tDUCATI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch(choixCreaVoiture){
            case 1:
                return MarqueVehicules.HARLEY;
            case 2:
                return MarqueVehicules.YAMAHA;
            case 3:
                return MarqueVehicules.DUCATI;
            default:
                System.out.println("Veuillez entrer un nombre valide svp !");
                return MarqueVehicules.TITANIC;
        }
    }

    public static String choixCouleurVehicule(){
        System.out.println("Veuillez choisir votre couleur :");
        Scanner scannerCouleur = new Scanner(System.in);
        String choixCouleur = scannerCouleur.nextLine();
        System.out.println("Votre véhicule sera donc de couleur "+choixCouleur+"\n");
        return choixCouleur;
    }

    public static ModeleVehicules choixModele(){
        System.out.println("Vous devez maintenant choisir votre modèle, voici les choix :\n");
        System.out.println("1 : \tMTLCA");
        System.out.println("2 : \tSLPKNT");
        System.out.println("3 : \tIC9KLS");
        System.out.println("4 : \tIRNMADN");
        System.out.println("5 : \tOPTH");
        System.out.println("6 : \tLECTRCCLLBY");
        System.out.println("7 : \tBBMTL");
        System.out.println("8 : \tDRMTHTR");
        System.out.print("Quel modèle voulez-vous ? ");
        Scanner scannerChoixModele = new Scanner(System.in);
        int choixModele = scannerChoixModele.nextInt();
        switch(choixModele){
            case 1:
                return ModeleVehicules.MTLCA;
            case 2:
                return ModeleVehicules.SLPKNT;
            case 3:
                return ModeleVehicules.IC9KLS;
            case 4:
                return ModeleVehicules.IRNMADN;
            case 5:
                return ModeleVehicules.OPTH;
            case 6:
                return ModeleVehicules.LECTRCCLLBY;
            case 7:
                return ModeleVehicules.BBMTL;
            case 8:
                return ModeleVehicules.DRMTHTR;
            case 1985:
                return ModeleVehicules.BTTF1985;
            default:
                System.out.println("Vu que vous voulez tout stress test on va s'amuser hein :)");
                return ModeleVehicules.TITANIC;
        }
    }

}
