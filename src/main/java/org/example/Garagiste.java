package org.example;

import java.awt.*;
import java.util.Scanner;

public class Garagiste extends Personnage implements Metiers {

    // Attribut
    private String[] competence; // je crée un tableau de compétence vide
    private int[] coutsCompetence ; // couts des réparations en forme de tableau
    private Voiture voitureEnCours ; // voiture en cours de réparation
    private int idCompetenceEnCours ; // Compétence en cours

    // Constructeur
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

        competence = new String[]{    // j'initialise avec possibilité 'en rajouter si besoin
                "\tRéparer la carrosserie ",
                "\tRéparer le moteur ",
                "\tRepeindre le véhicule ",
                "\tQuiter le garage \n" // toujours mettre en dernier
        };
        coutsCompetence = new int[]{60, 50, 70, 0}; // tableau des couts par rapport au tab des compétences
        voitureEnCours = null; // initialisation a zéro voiture en cours au départ
        idCompetenceEnCours = -1; // Aucune compétence en cours au départ

    }

    // Méthodes
    public Voiture getVoiture (MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire) {
        return new Voiture(marque, modele, couleur, proprietaire);// obtenir une voiture sans avoir a la stoker
    }


    @Override
    public void listerCompetence() {
        System.out.println( " Que voulez-vous qu " + this.getPseudo() + " fasse ? \n");
        for (int tache  = 0 ; tache < competence.length; tache++){
            System.out.println(tache + " : " + competence[tache]);  // Affiche chaque compétence avec son indice
        }

    }

    @Override
    public void listerCompetence(Personnage personnage) {  // sert uniquement à la class coiffeur

    }


    public void menu(Personnage joueur, Voiture voiture) { //afficher le menu et gérer les choix
        Scanner scanner = new Scanner(System.in);
        boolean quitter = false;

        while(!quitter) {
            System.out.print( "\t\t BIENVENU DANS LE GARAGE GTA ");
            System.out.print( "\n" + this.getPseudo() + " sera votre garagiste aujourd'hui, ");
            System.out.println( " voici les choix de réparation possible : ");
            listerCompetence(); //afficher les compétences dispo

            System.out.print("Entrez le numéro de la tâche que vous souhaitez réaliser : \n");
            String input = scanner.nextLine();  // Lire l'entrée de l'utilisateur
            int choixTache = 0;

            try {
                choixTache = Integer.parseInt(input); // converti string en int
            } catch (NumberFormatException e) { // si entré autre qu'un nombre
                System.out.println( " Entrée non valide , veuillez choisir un nombre  ! \n");
            }

            if (choixTache == competence.length - 1) { // pour selection quitter programme
                if(voitureEnCours != null ) {
                    System.out.println(" Avant de quitter le garage, vérifions si vous devez payer quelques choses ?");
                    facturerClient();
                }
                System.out.println(" Tout est en règle, à bientôt :) ");
                quitter = true; // sort de la boucle

            }

            else if (choixTache >=0 && choixTache < competence.length - 1) {
                effectuerLeTravail(choixTache, joueur, voiture);// si choix entre 0 et -1 effectue tache choisi
            } else {
                System.out.println(" Choix non valide, veuillez entrer un numéro entre 0 et " +
                        (competence.length - 2) + " ou " + (competence.length - 1) + " pour quitter !\n ");
            }

        }
    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
        this.voitureEnCours = voiture;  // stock voitutre et compétence pour réparation
        this.idCompetenceEnCours = idCompetence;

        switch (idCompetence) {
            case 0:
                reparerCarrosserie(personnage, voiture);
                break;
            case 1:
                reparerLeMoteur(personnage,voiture);
                break;
            case 2:
                String couleur = new String();
                repeindreLeVehicule(personnage,voiture,couleur);
                break;
            default:
                System.out.println("Tâche non reconnue.\n");
        }
    }

    // je crée les méthodes relatives aux différentes tâches

    public void reparerLeMoteur(Personnage client, Voiture voiture) {
            if (voiture.moteur.getPointDegats() == 100) {
                System.out.println(this.getPseudo() + " votre voiture est en parfait état aucune réparation nécessaire ");
            } else{
                client.payer(client, this, (100-voiture.moteur.getPointDegats()));
                voiture.moteur.setPointDegats(100); // Remet les points de dégâts du moteur à 100 après réparation
                System.out.println(this.getPseudo() + " a réparé le moteur. Les points de dégâts sont désormais au maximum ! \n");
            }
    }

    public void reparerCarrosserie(Personnage client, Voiture voiture) {
        if (voiture.getPointsDegats() == 100 ) {
            System.out.println(this.getPseudo() + "votre voiture est en parfait état aucune réparation nécessaire ");
        }else {
            client.payer(client, this, (100-voiture.getPointsDegats()));
            voiture.setPointsDegats(100); // Remet les points de dégâts à 100 après réparation
            System.out.println(this.getPseudo() + " a réparé la carrosserie. Les points de dégâts sont désormais au maximum !\n ");
    }

    public void repeindreLeVehicule(Personnage client, Voiture voiture, String couleur) { // changement couleur avec validation utilisateur
        Scanner scanner = new Scanner(System.in);
        int essais = 0;
        String nouvelleCouleur = null;

        while (essais < 3 ) { // 3 essais d'entrée avant reour menu
            System.out.println(" Veuillez entrer la nouvelle couleur de votre véhicule : \n ");
            nouvelleCouleur = scanner.nextLine();

            if (validerCouleur(nouvelleCouleur)) {  // valide l'entrée utilisateur
                appliquerPeinture(voiture, nouvelleCouleur);
                return;
            } else {
                essais++;
            }
        }

        if (essais == 3) {  // au bout de trois essais couleur non valide demande si continue
            System.out.print( " Etes-vous sûr de vouloir changer de couleur ? oui / non ? ");
            String reponse = scanner.nextLine();

            if (reponse.equalsIgnoreCase("oui")) {
                repeindreLeVehicule(voiture, couleur);
            } else {
                System.out.println(" J'annule la peinture ! ");
            }
        }
    }

    private boolean validerCouleur(String nouvelleCouleur) {  // vérif si entrée valide
        if (nouvelleCouleur == null || nouvelleCouleur.trim().isEmpty()) {
            System.out.println("La couleur n'a pas été changée, vous devez entrer une couleur valide !");
            return false;
        } else if (nouvelleCouleur.matches("\\d+")) { // enlève les nombres
            System.out.println("La couleur ne peut pas être composée uniquement de chiffres !");
            return false;
        } else if (!nouvelleCouleur.matches("[a-zA-Z]+")) { // enlève caractère spé
            System.out.print("La couleur ne peux pas contenir uniquement des caractères spéciaux ! ");
            return false;
        }
        return true;
    }

    private void appliquerPeinture(Voiture voiture, String couleur) {
        voiture.setCouleur(couleur);
        System.out.print(this.getPseudo() + " a repeint le véhicule en " + couleur + " , magnifique ! " );
    }

    @Override
    public void facturerClient() {
//        if (voitureEnCours == null ) {  // vérif aucune voiture déja en cours de réparation
//            System.out.println("Aucune voiture en cours de réparation, je n'ai donc rien a vous facturer ! ");
//            return;
//
//        }

        int montantFacture = coutsCompetence[idCompetenceEnCours]; // récupère le cout de la tache

        if (client.getArgent() >= montantFacture) {     // vérif si client peut payer
            payer(client, this, montantFacture);
            System.out.println(this.getPseudo() + " a facturé " + this.getPseudo() +" de " + montantFacture +
                     " € . ");
            System.out.println(" Le nouveau solde du client est de " + client.getArgent() + " € . ");
            System.out.println(" Le garagiste a augmenté son chiffre de " + this.getArgent() + " € .");
        } else {
            System.out.println(this.getPseudo()+ " n'a pas assez d'argent pour les réparation !");
        }

//        voitureEnCours = null;   // je remets le garage à zéro véhicule en cours
//        idCompetenceEnCours = -1;
    }


    // Guetteur et setteur pas sûr de l'utilité ?? dans ce code
    public String[] getCompetence() {
        return competence;
    }

    public void setCompetence(String[] competence) {
        this.competence = competence;
    }

    public Voiture getVoitureEnCours() {
        return voitureEnCours;
    }

    public void setVoitureEnCours(Voiture voitureEnCours) {
        this.voitureEnCours = voitureEnCours;
    }

    public int getIdCompetenceEnCours() {
        return idCompetenceEnCours;
    }

    public void setIdCompetenceEnCours(int idCompetenceEnCours) {
        this.idCompetenceEnCours = idCompetenceEnCours;
    }

    public int[] getCoutsCompetence() {
        return coutsCompetence;
    }

    public void setCoutsCompetence(int[] coutsCompetence) {
        this.coutsCompetence = coutsCompetence;
    }
}
