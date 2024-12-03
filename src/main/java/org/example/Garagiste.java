//package org.example;
//
//import java.awt.*;
//import java.util.Scanner;
//
//public class Garagiste extends Personnage implements Metiers {
//
//    // Attribut
//    private String[] competence; // je crée un tableau de compétence vide
//    private Voiture voitureEnCours; // voiture en cours de réparation
//    private int idCompetenceEnCours; // Compétence en cours
//
//    // Constructeur
//    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
//        super(pseudo, longueurCheveux, taille, sexe);
//
//        competence = new String[]{    // j'initialise avec possibilité 'en rajouter si besoin
//                "\tRéparer la carrosserie ",
//                "\tRéparer le moteur ",
//                "\tRepeindre le véhicule ",
//                "\tQuiter le garage \n" // toujours mettre en dernier
//        };
//        voitureEnCours = null; // initialisation a zéro voiture en cours au départ
//        idCompetenceEnCours = -1; // Aucune compétence en cours au départ
//
//    }
//
//    // Méthodes
//
//    @Override
//    public void listerCompetence() {
//        System.out.println(" Que voulez-vous qu " + this.getPseudo() + " fasse ? \n");
//        for (int tache = 0; tache < competence.length; tache++) {
//            System.out.println(tache + " : " + competence[tache]);  // Affiche chaque compétence avec son indice
//        }
//
//    }
//
//    @Override
//    public void listerCompetence(Personnage personnage) {  // sert uniquement à la class coiffeur
//
//    }
//
//
//    public void menu(Personnage joueur, Voiture voiture) { //afficher le menu et gérer les choix
//        Scanner scanner = new Scanner(System.in);
//        boolean quitter = false;
//
//        while (!quitter) {
//            System.out.print("\t\t BIENVENU DANS LE GARAGE GTA ");
//            System.out.print("\n" + this.getPseudo() + " sera votre garagiste aujourd'hui, ");
//            System.out.println(" voici les choix de réparation possible : ");
//            listerCompetence(); //afficher les compétences dispo
//
//            System.out.print("Entrez le numéro de la tâche que vous souhaitez réaliser : \n");
//            String input = scanner.nextLine();  // Lire l'entrée de l'utilisateur
//            int choixTache = 0;
//
//            try {
//                choixTache = Integer.parseInt(input); // converti string en int
//            } catch (NumberFormatException e) { // si entré autre qu'un nombre
//                System.out.println(" Entrée non valide , veuillez choisir un nombre  ! \n");
//            }
//
//            if (choixTache == competence.length - 1) { // pour selection quitter programme
//                if (voitureEnCours != null) {
//                    System.out.println(" Avant de quitter le garage, vérifions si vous devez payer quelques choses ?");
//                    facturerClient();
//                }
//                System.out.println(" Tout est en règle, à bientôt :) ");
//                quitter = true; // sort de la boucle
//
//            } else if (choixTache >= 0 && choixTache < competence.length - 1) {
//                effectuerLeTravail(choixTache, joueur, voiture);// si choix entre 0 et -1 effectue tache choisi
//            } else {
//                System.out.println(" Choix non valide, veuillez entrer un numéro entre 0 et " +
//                        (competence.length - 2) + " ou " + (competence.length - 1) + " pour quitter !\n ");
//            }
//
//        }
//    }
//
//    @Override
//    public void effectuerLeTravail(int idCompetence, Personnage client, Voiture voiture) {
//        this.voitureEnCours = voiture;  // stock voitutre et compétence pour réparation
//        this.idCompetenceEnCours = idCompetence;
//
//        switch (idCompetence) {
//            case 1:
//                reparerCarrosserie(client, voiture);
//                break;
//            case 2:
//                reparerLeMoteur(client, voiture);
//                break;
//            case 3:
//                repeindreLeVehicule(client, voiture);
//                break;
//            default:
//                System.out.println("Tâche non reconnue.\n");
//        }
//    }
//
//    // je crée les méthodes relatives aux différentes tâches
//
//    public void reparerLeMoteur(Personnage client, Voiture voiture) {
//        if (voiture.moteur.getPointDegats() == 100) {
//            System.out.println(this.getPseudo() + " votre moteur est en parfait état aucune réparation nécessaire ");
//        } else {
//            int coutReparation = 100 - voiture.moteur.getPointDegats();
//            if (client.payer(client, this, coutReparation)) {
//                voiture.moteur.setPointDegats(100);
//                System.out.println("Moteur réparé. Prêt à démarrer !");
//            } else {
//                System.out.println("Réparation annulée : fonds insuffisants.");
//            }
//        }
//    }
//
//    public void reparerCarrosserie(Personnage client, Voiture voiture) {
//        if (voiture.getPointsDegats() == 100) {
//            System.out.println(this.getPseudo() + "votre voiture est en parfait état aucune réparation nécessaire ");
//        } else {
//            int coutReparation = 100 - voiture.getPointsDegats();
//            if (client.payer(client, this, coutReparation)) {
//                voiture.setPointsDegats(100);
//                System.out.println("Carrosserie réparée. La voiture est comme neuve !");
//            } else {
//                System.out.println("Réparation annulée : fonds insuffisants.");
//            }
//        }
//    }
//
//    public void repeindreLeVehicule(Personnage client, Voiture voiture) { // changement couleur avec validation utilisateur
//        Scanner scanner = new Scanner(System.in);
//        int essais = 0;
//        String nouvelleCouleur = null;
//        int coutPeinture = 50;
//
//        while (essais < 3) { // au bout de trois essais retour au menu
//            System.out.println(" Veuillez entrer la nouvelle couleur de votre véhicule : \n ");
//            nouvelleCouleur = scanner.nextLine().trim();
//
//            if (nouvelleCouleur.matches("[a-zA-Z]+")) {  // lettre uniquement validé
//                if (client.payer(client, this, coutPeinture)) {
//                    voiture.setCouleur(nouvelleCouleur);
//                    System.out.println(" Votre véhicule a été repeint en " + nouvelleCouleur + ".");
//                    return;
//                } else {
//                    System.out.print(" Peinture annulée , vous n'avez pas assez d'argent ");
//                    return;
//                }
//            } else if (nouvelleCouleur.matches("\\d+")) { // Vérifie si l'entrée sont des nombres
//                System.out.println("Une couleur ne peut pas être un nombre !");
//            } else {
//                System.out.println("Entrée invalide. Veuillez entrer une couleur correcte.");
//            }
//
//            essais++;
//        }
//
//        if (essais == 3) {// Si les trois essais échouent, demander confirmation
//            System.out.print("Voulez-vous vraiement changer la couleur de votre véhicule ? (oui/non) : ");
//            String reponse = scanner.nextLine().trim();
//
//            if (reponse.equalsIgnoreCase("oui")) {
//                repeindreLeVehicule(client, voiture); // Relance la méthode
//            } else {
//                System.out.println("J'annule la peinture !");
//            }
//        }
//    }
//
//
//    @Override
//    public void facturerClient() {
//        int montantFacture = 50; // Coût fixe pour la peinture
//        if (voitureEnCours.getProprietaire().payer(personnage, this,montantFacture)) {
//            System.out.println("Facture réglée : " + montantFacture + "€.");
//            System.out.println("Le nouveau solde du client est de " + voitureEnCours.getProprietaire().getArgent() + "€.");
//        } else {
//            System.out.println("Le client ne peut pas payer la facture !");
//        }
//
//        voitureEnCours = null; // Réinitialisation après facturation
//        idCompetenceEnCours = -1; // Aucune compétence en cours
//    }
//}