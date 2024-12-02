package org.example;

import java.awt.*;
import java.util.Scanner;

public class Garagiste extends Personnage implements Metiers {

    // Attribut
    private String[] competence; // je crée un tableau de compétence vide

    // Constructeur
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

        competence = new String[]{    // j'initialise avec possibilité 'en rajouter si besoin
                "\tRéparer la carrosserie ",
                "\tRéparer le moteur ",
                "\tRepeindre le véhicule ",
                "\tQuiter le garage \n" // toujours mettre en dernier
        };
    }

    // Méthodes
    public Voiture getVoiture (MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire) {
        return new Voiture(marque, modele, couleur, proprietaire);// obtenir une voiture sans avoir a la stoker
    }


    @Override
    public void listerCompetence() {
        System.out.println( " Que voulez-vous qu " + getPseudo() + " fasse ? \n");
        for (int tache  = 0 ; tache < competence.length; tache++){
            System.out.println(tache + " : " + competence[tache]);  // Affiche chaque compétence avec son indice
        }

    }

    @Override
    public int listerCompetence(Personnage personnage) {
        return 0;
    }

    public void afficher(Voiture voiture) { //afficher le menu et gérer les choix
        Scanner scanner = new Scanner(System.in);
        boolean quitter = false;

        while(!quitter) {
            System.out.print( "\n" + getPseudo() + " sera votre garagiste aujourd'hui, ");
            System.out.println( " voici les choix de réparation possible : \n");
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
                System.out.println(getPseudo() + ". À bientôt !\n\n");
                quitter = true; // sorti de la boucle
            }

            else if (choixTache >=0 && choixTache < competence.length - 1) {
                effectuerLeTravail(choixTache, this, voiture);// si choix entre 0 et -1 effectue tache choisi
            } else {
                System.out.println(" Choix non valide, veuillez entrer un numéro entre 0 et " +
                        (competence.length - 2) + " ou " + (competence.length - 1) + " pour quitter !\n ");
            }

        }
    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage personnage, Voiture voiture) {
        switch (idCompetence) {
            case 0:
                reparerCarrosserie(voiture);
                break;
            case 1:
                reparerLeMoteur(voiture);
                break;
            case 2:
                repeindreLeVehicule(voiture);
                break;
            default:
                System.out.println("Tâche non reconnue.\n");
        }
    }

    // je crée les méthodes relatives aux différentes tâches
    public void reparerLeMoteur(Voiture voiture) {
        voiture.moteur.setPointDegats(100); // Remet les points de dégâts du moteur à 100 après réparation
        System.out.println(getPseudo() + " a réparé le moteur. Les points de dégâts sont désormais au maximum ! \n");
    }

    public void reparerCarrosserie(Voiture voiture) {
        voiture.setPointsDegats(100); // Remet les points de dégâts à 100 après réparation
        System.out.println(getPseudo() + " a réparé la carrosserie. Les points de dégâts sont désormais au maximum !\n ");
    }

    public void repeindreLeVehicule(Voiture voiture) { // changement couleur avec validation utilisateur
        Scanner scanner = new Scanner(System.in);
        int essais = 0;
        String nouvelleCouleur = null;

        while (essais < 3 ){ // au bout de trois essais retour au menu
            System.out.println( " Veuillez entrer la nouvelle couleur de votre véhicule : \n ");
            nouvelleCouleur = scanner.nextLine();

            if (validerCouleur(nouvelleCouleur)) {  // valide l'entrée utilisateur
                appliquerPeinture(voiture, nouvelleCouleur);
                return;
            }else {
                essais++;
            }    }


        if (essais == 3) {  // au bout de trois essais couleur non valide
            System.out.print( " Etes-vous sûr de vouloir changer de couleur ? oui / non ? ");
            String reponse = scanner.nextLine();

            if (reponse.equalsIgnoreCase("oui")) {
                repeindreLeVehicule(voiture);
            } else {
                System.out.println(" J'annule la peinture ! ");
            }
        }
    }

    private boolean validerCouleur(String nouvelleCouleur) {  // vérif si entrée valide
        if (nouvelleCouleur == null || nouvelleCouleur.trim().isEmpty()) {
            System.out.println("La couleur n'a pas été changée, vous devez entrer une couleur valide !");
            return false;
        } else if (nouvelleCouleur.matches("\\d+")) {
            System.out.println("La couleur ne peut pas être composée uniquement de chiffres !");
            return false;
        } else if (!nouvelleCouleur.matches("[a-zA-Z\\s+]")) {
            System.out.print("La couleur ne peux pas contenir uniquement des caractères spéciaux ! ");
            return false;
        }
        return true;
    }

    private void appliquerPeinture(Voiture voiture, String couleur) {
        voiture.setCouleur(couleur);
        System.out.println(getPseudo() + " a repeint le véhicule en " + couleur + " , magnifique ! " );
    }

    @Override
    public void facturerClient() {
        System.out.println("\n" +getPseudo() + " a facturé le client . \n");

    }

    // Guetteur et setteur pas sûr de l'utilité ?? dans ce code
    public String[] getCompetence() {
        return competence;
    }

    public void setCompetence(String[] competence) {
        this.competence = competence;
    }

}
