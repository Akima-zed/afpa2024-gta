package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Garagiste extends Personnage implements Metiers {

    // Attributs
    private String[] competence; // Liste des compétences disponibles
    Voiture voitureEnCours; // Voiture en cours de réparation
    private int idCompetenceEnCours; // Compétence en cours
    private List<String> detailReparations; // Liste des détails des réparations effectuées
    int totalFacture; // Montant total de la facture

    // Constructeur
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

        competence = new String[]{
                "Réparer la carrosserie",
                "Réparer le moteur",
                "Repeindre le véhicule",
                "Quitter le garage"
        };
        voitureEnCours = null; // Initialisation à aucune voiture
        idCompetenceEnCours = -1; // Aucune compétence en cours
        detailReparations = new ArrayList<>();
        totalFacture = 0; // Initialisation du total de la facture
    }

    // Méthodes

    @Override
    public void listerCompetence() {
        System.out.println("\nQue voulez-vous que " + this.getPseudo() + " fasse aujourd'hui ? \n");
        for (int tache = 0; tache < competence.length; tache++) {
            System.out.println((tache +1 ) + " : " + competence[tache]);
        }
    }

    @Override
    public void listerCompetence(Personnage personnage) { // Pas utilisé ici concerne Class coiffeur
    }

    public void menu(Personnage joueur, Voiture voiture) {
        Scanner scanner = new Scanner(System.in);
        boolean quitter = false;

        System.out.println("\n\t\t=== BIENVENUE DANS LE GARAGE GTA ===");
        System.out.println("\nBonjour "+joueur.getPseudo()+" ! "+this.getPseudo()+" sera votre garagiste aujourd'hui.");

        this.voitureEnCours = voiture;// j'attribut la voiture du joueur a la voiture en cours


        while (!quitter) {

            listerCompetence();

            System.out.print("\nEntrez le numéro de la réparation que vous souhaitez réaliser : ");
            String input = scanner.nextLine();
            int choixTache ;

            try {
                choixTache = Integer.parseInt(input) -1 ; // a cause du décalage du tableau
            } catch (NumberFormatException e) {
                System.out.println("Entrée non valide, veuillez entrer un nombre !");
                continue;
            }


            if (choixTache == competence.length - 1) {
                facturerClient(); // Afficher la facture avant de quitter
                System.out.println(" Merci " + joueur.getPseudo() + " d'avoir choisi notre garage :) ");
                quitter = true;
            } else if (choixTache >= 0 && choixTache < competence.length - 1) {
                effectuerLeTravail(choixTache, joueur, voiture);
                demanderContinuerOuFacture(scanner, joueur, voiture); // Demande si faire une autre réparation

            } else {
                System.out.println("Choix non valide, essayez à nouveau.");
            }
        }
    }

    void demanderContinuerOuFacture(Scanner scanner, Personnage joueur, Voiture voiture) {
        System.out.println("\nSouhaitez-vous effectuer une autre réparation ou voir la facture ?");
        System.out.println("1 : Faire une autre réparation ? ");
        System.out.println("2 : Voir la facture et quitter le garage .");

        String choix = scanner.nextLine();

        if (choix.equals("1")) {

        } else if (choix.equals("2")) {
            facturerClient();
        } else {
            System.out.println("Choix non valide. Retour au menu principal.");
        }
    }

    @Override
    public void effectuerLeTravail(int idCompetence, Personnage client, Voiture voiture) {
        this.voitureEnCours = voiture;
        this.idCompetenceEnCours = idCompetence;

        switch (idCompetence) {
            case 0 -> reparerCarrosserie(client, voiture);
            case 1 -> reparerLeMoteur(client, voiture);
            case 2 -> repeindreLeVehicule(client, voiture);
            default -> System.out.println("Tâche non reconnue.");
        }
    }

    public void reparerCarrosserie(Personnage client, Voiture voiture) {
        if (voiture.getPointsDegats() == 100) {
            System.out.println(this.getPseudo() + " : La carrosserie est déjà en parfait état.");
        } else {
            int coutReparation = 100 - voiture.getPointsDegats();
            if (client.payer(client, this, coutReparation)) {
                voiture.setPointsDegats(100);
                totalFacture += coutReparation;
                detailReparations.add("Réparation de la carrosserie : " + coutReparation + " €.");
                System.out.println("Carrosserie réparée. La voiture est comme neuve !");
                System.out.println("Montant de la réparation : " + coutReparation + " €.");
            } else {
                System.out.println("Fonds insuffisants. Réparation annulée.");
            }
        }
    }

    public void reparerLeMoteur(Personnage client, Voiture voiture) {
        if (voiture.moteur.getPointDegats() == 100) {
            System.out.println(this.getPseudo() + " : Le moteur est déjà en parfait état.");
        } else {
            int coutReparation = 100 - voiture.moteur.getPointDegats();
            if (client.payer(client, this, coutReparation)) {
                voiture.moteur.setPointDegats(100);
                totalFacture += coutReparation;
                detailReparations.add(" Réparation du moteur : " + coutReparation+ " € .");
                System.out.println("Moteur réparé. La voiture est prête à démarrer !");
                System.out.println("Montant de la réparation : " + coutReparation + " €.");
            } else {
                System.out.println("Fonds insuffisants. Réparation annulée.");
            }
        }
    }

    public void repeindreLeVehicule(Personnage client, Voiture voiture) {
        Scanner scanner = new Scanner(System.in);
        int essais = 0;
        int coutPeinture = 50;

        while (essais < 3) {
            System.out.print("Entrez la nouvelle couleur de votre véhicule : ");
            String nouvelleCouleur = scanner.nextLine().trim();

            if (nouvelleCouleur != null && !nouvelleCouleur.isEmpty() && nouvelleCouleur.matches("^[a-zA-Z]+$")){
                if (client.payer(client, this, coutPeinture)) {
                    voiture.setCouleur(nouvelleCouleur);
                    totalFacture += coutPeinture;
                    detailReparations.add(" Peinture du véhicule : " + coutPeinture+" € .");
                    System.out.println("Votre véhicule a été repeint en " + nouvelleCouleur + ".");
                    System.out.println("Montant de la peinture : " + coutPeinture + " €.");
                    return;
                } else {
                    System.out.println("Fonds insuffisants. Peinture annulée.");
                    return;
                }
            } else {
                System.out.println("Entrée invalide. Veuillez entrer un nom de couleur valide.");
            }
            essais++;
        }
        System.out.println("Trop d'essais infructueux. Retour au menu principal.");
    }

    @Override
    public void facturerClient() {
        if (voitureEnCours == null || idCompetenceEnCours == -1) {
            System.out.println("Aucune réparation effectuée. Rien à facturer.");
            return;
        }


        System.out.println("\n======== FACTURE ========\n");
        System.out.println( "Véhicule : " +voitureEnCours.getMarque() + " - " +voitureEnCours.getModele());
        for (String reparation : detailReparations) {
            System.out.println(reparation);
        }
        System.out.println("\t\tTOTAL : " + totalFacture + " €.");

        voitureEnCours = null;
        idCompetenceEnCours = -1;
        detailReparations.clear(); // Réinitialiser les détails des réparations
        totalFacture = 0; // Réinitialiser la facture
    }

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

    public List<String> getDetailReparations() {
        return detailReparations;
    }

    public void setDetailReparations(List<String> detailReparations) {
        this.detailReparations = detailReparations;
    }

    public int getTotalFacture() {
        return totalFacture;
    }

    public void setTotalFacture(int totalFacture) {
        this.totalFacture = totalFacture;
    }
}
