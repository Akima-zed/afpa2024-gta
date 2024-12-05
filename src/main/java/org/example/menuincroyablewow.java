package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class menuincroyablewow {

    /**
     * Méthode qui affiche notre menu de sélection de quoi faire avec les véhicules
     * @param joueur Joueur qui sera passé dans les autres méthodes plus bas
     */
    public static void menuVehicules(Personnage joueur) {
        while (true) {
            System.out.println("Bienvenue dans notre menu des véhicules !");
            System.out.println("Que voulez-vous faire aujourd'hui ?");
            System.out.println("1. Choisir Une Voiture");
            System.out.println("2. Choisir Une Avion");
            System.out.println("3. Choisir Une Bateau");
            System.out.println("4. Choisir Une Moto");
            System.out.println("5. Choisir Une Camion");
            System.out.println("6. Liste des véhicules disponibles");
            System.out.println("7. Créer un nouveau véhicule");
            System.out.print("8. Quitter");
            Scanner scannerVehicules = new Scanner(System.in);

            int choixScanner = scannerVehicules.nextInt();

            switch (choixScanner) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    afficherVehicules(joueur, choixScanner);
                    break;
                case 7:
                    creerVehicule(joueur);
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Veuillez choisir un nombre valide svp !");
                    break;
            }
        }
    }

    /**
     * Méthode pour afficher les véhicules disponibles par type et ensuite pouvoir les choisir
     * @param joueur Le joueur qui possède ces véhicules
     * @param information Aucune idée
     */
    public static void afficherVehicules(Personnage joueur, int information) {
        int compt = 1;
        List<Vehicules> vehiculesList = new ArrayList<>();

        if (joueur.getVehicules().isEmpty()) {
            System.out.println("Vous n'avez aucun véhicule en votre possession.");
        } else {
            if (information == 1) {System.out.println("Menu Voiture");}
            else if (information == 2) {System.out.println("Menu Avion");}
            else if (information == 3) {System.out.println("Menu Bateau");}
            else if (information == 4) {System.out.println("Menu Moto");}
            else if (information == 5) {System.out.println("Menu Moto");}
            else if (information == 6) {System.out.println("Liste des véhicules disponibles pour "+joueur.getPseudo()+" : ");}

            for (Vehicules vehicules : joueur.getVehicules()) {
                switch (information) {
                    case 1:
                        if (vehicules instanceof Voiture) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 2:
                        if (vehicules instanceof Avion) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 3:
                        if (vehicules instanceof Bateau) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 4:
                        if (vehicules instanceof Moto) {
                            System.out.print(compt + " \t");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 5:
                        if (vehicules instanceof Camion) {
                            System.out.print(compt + " \t ");
                            vehicules.afficherInfosVehicule();
                            vehiculesList.add(vehicules);
                            compt++;
                        }
                        break;
                    case 6:
                        System.out.print(compt + "\t" + vehicules.getClass().getSimpleName() + ":\t");
                        vehicules.afficherInfosVehicule();
                        compt++;
                        break;

                }
            }
        }

        if (information == 6){
            System.out.println("\nPress any button to return to the main vehicle menu!");
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            return;
        } else {
            System.out.println("Souhaitez-vous :");
            System.out.println("1 - \tSélectionner un véhicule");
            System.out.println("2 - \tRetourner au menu principal");
            Scanner scannerChoixVoiture = new Scanner(System.in);
            int choixMenuVehicules = scannerChoixVoiture.nextInt();
            switch (choixMenuVehicules){
                case 1:
                    Scanner scanner = new Scanner(System.in);
                    System.out.println("Select the car:");
                    int selection = scanner.nextInt();
                    menuVehiculesAvance(vehiculesList, selection, joueur);
                    break;
                case 2:
                    return;
            }
        }
    }

    /**
     * Nous permet de pouvoir choisir un véhicule
     * @param vehiculesList La liste des véhicules disponibles à choisir
     * @param position Aucune idée
     * @param joueur Le joueur qui possède ces véhicules qu'on va passer aux autres méthodes
     */
    public static void menuVehiculesAvance(List<Vehicules> vehiculesList, int position, Personnage joueur) {

        int positionVoiture = position - 1;
        if (vehiculesList.get(positionVoiture) == null){
            System.out.println("This car dont exist!");
        } else{
            menuVehicules(vehiculesList.get(positionVoiture), joueur);
        }
    }

    /**
     * Affiche les méthodes disponibles pour un véhicule
     * @param vehicule Le véhicule qu'on va utiliser
     * @param joueur Le joueur qui va le faire
     */
    public static void menuVehicules(Vehicules vehicule, Personnage joueur){
        System.out.println("Que voulez-vous faire avec votre "+vehicule.getMarque()+" - "+vehicule.getModele()+" ?");
        while (true) {
            vehicule.afficherMethodes();
            System.out.print("Que voulez-vous faire ? ");
            Scanner scannerVehicule = new Scanner(System.in);
            int choixMenuVehicules = scannerVehicule.nextInt();
            switch (choixMenuVehicules){
                case 1:
                    vehicule.afficherVehicule();
                    break;
                case 2:
                    vehicule.conduire(joueur);
                    break;
                case 3:
                    vehicule.sortirVehicule(joueur);
                    break;
                case 4:
                    vehicule.tomberEau();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Choisissez un bon numéro par pitié");
            }
        }
    }


    /**
     * Permet juste de créer un véhicule et l'ajouter à l'inventaire du joueur
     * @param joueur Le joueur qui va recevoir le véhicule
     */
    public static void creerVehicule(Personnage joueur) {
        System.out.println("Bienvenue dans notre menu de création de véhicules !");
        System.out.println("\nIci, vous pouvez créer :");
        System.out.println("1. Une Voiture");
        System.out.println("2. Un Avion");
        System.out.println("3. Un Bateau");
        System.out.println("4. Un Camion");
        System.out.println("5. Une Moto");
        System.out.println("6. Quitter");
        Scanner scannerCreaVehicules = new Scanner(System.in);
        System.out.print("\nQue choisissez-vous ?");
        int choixCreaVehicules = scannerCreaVehicules.nextInt();
        switch (choixCreaVehicules) {
            case 1:
                MarqueVehicules marqueVoiture = creerVoiture();
                String couleurVoiture = choixCouleurVehicule();
                ModeleVehicules modeleVoiture = choixModele();
                joueur.getVehicules().add(new Voiture(marqueVoiture, modeleVoiture, couleurVoiture, joueur));
                System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueVoiture.toString() + " "
                        + modeleVoiture.toString() + " de couleur " + couleurVoiture + " !");
                break;
            case 2:
                // Taper ça 5 fois et juste modifier un mot ça m'a rendu fou sachez-le
                MarqueVehicules marqueAvion = creerAvion();
                String couleurAvion = choixCouleurVehicule();
                ModeleVehicules modeleAvion = choixModele();
                joueur.getVehicules().add(new Avion(marqueAvion, modeleAvion, couleurAvion, joueur));
                System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueAvion.toString() + " "
                        + modeleAvion.toString() + " de couleur " + couleurAvion + " !");
                break;
            case 3:
                MarqueVehicules marqueBateau = creerBateau();
                String couleurBateau = choixCouleurVehicule();
                ModeleVehicules modeleBateau = choixModele();
                joueur.getVehicules().add(new Bateau(marqueBateau, modeleBateau, couleurBateau, joueur));
                System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueBateau.toString() + " "
                        + modeleBateau.toString() + " de couleur " + couleurBateau + " !");
                break;
            case 4:
                MarqueVehicules marqueCamion = creerCamion();
                String couleurCamion = choixCouleurVehicule();
                ModeleVehicules modeleCamion = choixModele();
                joueur.getVehicules().add(new Camion(marqueCamion, modeleCamion, couleurCamion, joueur));
                System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueCamion.toString() + " "
                        + modeleCamion.toString() + " de couleur " + couleurCamion + " !");
                break;
            case 5:
                MarqueVehicules marqueMoto = creerMoto();
                String couleurMoto = choixCouleurVehicule();
                ModeleVehicules modeleMoto = choixModele();
                joueur.getVehicules().add(new Moto(marqueMoto, modeleMoto, couleurMoto, joueur));
                System.out.println(joueur.getPseudo() + " possède maintenant une " + marqueMoto.toString() + " "
                        + modeleMoto.toString() + " de couleur " + couleurMoto + " !");
                break;
            case 6:
                return;
            default:
                System.out.println("Non mais faut arrêter de tout stress test par pitié...");
        }
    }

    /**
     * Créé la voiture avec les infos voulues
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerVoiture() {
        // On aurait pu faire une seule fonction, mais je (Morgan) voulait qu'il y ait des marques
        // Différentes selon l'engin. Bonus point si vous trouvez l'easter egg dans regarder le code
        System.out.println("Vous avez donc décidé de créer une voiture, félicitations !");
        System.out.println("Vous pouvez créer ces voitures : ");
        System.out.println("1. AUDI");
        System.out.println("2. FERRARI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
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

    /**
     * Créé l'avion avec les infos voulues
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerAvion() {
        System.out.println("Vous avez donc décidé de créer un avion, félicitations !");
        System.out.println("Vous pouvez créer ces avions : ");
        System.out.println("1. AIRBUS");
        System.out.println("2. GUIMBAL");
        System.out.println("3. SOCATA");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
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

    /**
     * Créé le bateau avec les infos voulues
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerBateau() {
        System.out.println("Vous avez donc décidé de créer un bateau, félicitations !");
        System.out.println("Vous pouvez créer ces bateaux : ");
        System.out.println("1. ACM");
        System.out.println("2. OCEA");
        System.out.println("3. PRESTIGE");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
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

    /**
     * Créé le camion avec les infos voulues
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerCamion() {
        System.out.println("Vous avez donc décidé de créer un camion, félicitations !");
        System.out.println("Vous pouvez créer ces camions : ");
        System.out.println("1. MAN");
        System.out.println("2. IVECO");
        System.out.println("3. SCANIA");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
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

    /**
     * Créé la moto avec les infos voulues
     * @return renvoie la marque, TITANIC si l'input est mauvais
     */
    public static MarqueVehicules creerMoto() {
        System.out.println("Vous avez donc décidé de créer une moto, félicitations !");
        System.out.println("Vous pouvez créer ces motos : ");
        System.out.println("1. HARLEY");
        System.out.println("2. YAMAHA");
        System.out.println("3. DUCATI");
        Scanner scannerCreaVoiture = new Scanner(System.in);
        System.out.print("Que choisissez-vous ?");
        int choixCreaVoiture = scannerCreaVoiture.nextInt();
        switch (choixCreaVoiture) {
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

    /**
     * Permet de choisir la couleur de sa voiture
     * @return Renvoie un string qui correspong à la couleur
     */
    public static String choixCouleurVehicule() {
        System.out.println("Veuillez choisir votre couleur :");
        Scanner scannerCouleur = new Scanner(System.in);
        String choixCouleur = scannerCouleur.nextLine();
        System.out.println("Votre véhicule sera donc de couleur " + choixCouleur + "\n");
        return choixCouleur;
    }

    /**
     * Permet de choisir un modèle pour notre véhicule. Comme il n'y a pas de modèle spécifique par véhicule osef
     * @return renvoie le Modèle choisi
     */
    public static ModeleVehicules choixModele() {
        System.out.println("Vous devez maintenant choisir votre modèle, voici les choix :\n");
        System.out.println("1. MTLCA");
        System.out.println("2. SLPKNT");
        System.out.println("3. IC9KLS");
        System.out.println("4. IRNMADN");
        System.out.println("5. OPTH");
        System.out.println("6. LECTRCCLLBY");
        System.out.println("7. BBMTL");
        System.out.println("8. DRMTHTR");
        System.out.print("Quel modèle voulez-vous ? ");
        Scanner scannerChoixModele = new Scanner(System.in);
        int choixModele = scannerChoixModele.nextInt();
        switch (choixModele) {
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
