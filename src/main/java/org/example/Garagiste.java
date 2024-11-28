package org.example;

import java.util.Scanner;

public class Garagiste extends Personnage implements Metiers {

    // Attribut
    private String[] competence; // je crée un tableau de compétence vide

    // Constructeur
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

        competence = new String[]{    // j'initialise avec possibilité 'en rajouter si besoin
                "Réparer la carrosserie ",
                "Réparer le moteur ",
                "Repeindre le véhicule ",
                "Quiter le garage " // toujours mettre en dernier
        };
    }

    // Méthode
    @Override
    public void listerCompetence() {
        System.out.println( " Compétence disponible pour " + getPseudo() + " : ");
        for (int tache  = 0 ; tache < competence.length; tache++){
            System.out.println(tache + " : " + competence[tache]);  // Affiche chaque compétence avec son indice
        }

    }

    public void afficher(Voiture voiture) { //afficher le menu et gérer les choix
        Scanner scanner = new Scanner(System.in);
        boolean quitter = false;

        while(!quitter) {
            System.out.println( getPseudo() + " sera votre garagiste aujourd'hui . ");
            System.out.println( " Voici les choix de réparation possible : ");
            listerCompetence(); //afficher les compétences dispo

            System.out.print("Entrez le numéro de la tâche que vous souhaitez réaliser : ");
            String input = scanner.nextLine();  // Lire l'entrée de l'utilisateur
            int choixTache = 0;

            try {
                choixTache = Integer.parseInt(input); // converti string en int
            } catch (NumberFormatException e) { // si entré autre qu'un nombre
                System.out.println( " Entrée non valide , veuillez choisir un nombre  ! ");
            }

            if (choixTache == competence.length - 1) { // pour selection quitter programme
                System.out.println(getPseudo() + ". À bientôt !");
                quitter = true; // sorti de la boucle
            }

            else if (choixTache >=0 && choixTache < competence.length - 1) {
                effectuerLeTravail(choixTache, this, voiture);// si choix entre 0 et -1 effectue tache choisi
            } else {
                System.out.println(" Choix non valide, veuillez entrer un numéro entre 0 et " +
                        (competence.length - 2) + " ou " + (competence.length - 1) + " pour quitter ! ");
            }

        }
    }

    public void getVoiture (String marque, String modele, String couleur, Personnage proprietaire) {
        Voiture voiture = new Voiture(marque, modele, couleur, proprietaire);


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
                System.out.println("Tâche inconnue.");
        }
    }

    // je crée les méthodes relatives aux différentes tâches
    public void reparerLeMoteur(Voiture voiture) {
        System.out.println( getPseudo() + " répare le moteur du véhicule. ");
        voiture.moteur.setPointDegats(100);  // remet les point de dégat au max après réparation
    }

    public void reparerCarrosserie(Voiture voiture) {
        System.out.println( getPseudo() + " répare la carrosserie du véhicule. ");
        voiture.setPointsDegats(100);
    }

    public void repeindreLeVehicule(Voiture voiture) {
        System.out.println( getPseudo() + " repeint le véhicule. ");
        Scanner scanner = new Scanner(System.in); // demander quelle couleur pour voiture
        System.out.println( " Veuillez choisir votre nouvelle couleur :  ");
        String nouvelleCouleur = scanner.nextLine();
        voiture.setCouleur(nouvelleCouleur); // couleur de la voiture changée !
    }

    @Override
    public void facturerClient() {
        System.out.println( getPseudo() + " a facturé le client . ");

    }


    // Guetteur et setteur pas sûr de l'utilité ?? dans ce code
    public String[] getCompetence() {
        return competence;
    }

    public void setCompetence(String[] competence) {
        this.competence = competence;
    }

}
