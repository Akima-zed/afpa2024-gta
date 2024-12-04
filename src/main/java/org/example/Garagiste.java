package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Garagiste extends Personnage implements Metiers {

    // Attributs
    private String[] competence; // Liste des compétences disponibles
    private Voiture voitureEnCours; // Voiture en cours de réparation
    private int idCompetenceEnCours; // Compétence en cours
    private List<String> detailReparations; // Liste des détails des réparations effectuées
    private int totalFacture; // Montant total de la facture
    private List<Voiture> vehiculesEnVente ; // Liste des véhicules disponibles à la vente
    private List<Voiture> stockVehicule = new ArrayList<>();// véhicules disponibles chez le garagiste

    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe, List<Voiture> vehiculesEnVente) {
        super(pseudo, longueurCheveux, taille, sexe);
    }

    // Constructeur
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe) {
        super(pseudo, longueurCheveux, taille, sexe);

         competence = new String[]{
                "Réparer la carrosserie",
                "Réparer le moteur",
                "Repeindre le véhicule",
                "Effectuer une transaction (Achat / vente véhicule)",
                "Quitter le garage"
        };
         voitureEnCours = null; // Initialisation à aucune voiture
         idCompetenceEnCours = -1; // Aucune compétence en cours
         detailReparations = new ArrayList<>(); // Initialisation de la liste
         totalFacture = 0; // Initialisation du total de la facture
         vehiculesEnVente = new ArrayList<>();
         stockVehicule = new ArrayList<>();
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
                choixTache = Integer.parseInt(input) -1 ; // a cause du décalage de l'index tableau
            } catch (NumberFormatException e) {
                System.out.println("Entrée non valide, veuillez entrer un nombre !");
                continue;
            }

            switch (choixTache) {
                case 0, 1, 2 -> {
                    effectuerLeTravail(choixTache, joueur, voiture);
                    demanderContinuerOuFacture(scanner, joueur, voiture);
                }
                case 3 -> {
                    menuAchatVente(joueur);
                }
                case 4 -> {
                    // Option de quitter
                    facturerClient();
                    System.out.println("Merci " + joueur.getPseudo() + " d'avoir choisi notre garage !");
                    quitter = true; // Mettre quitter à true pour sortir de la boucle
                }
                default -> System.out.println("Choix non valide, essayez à nouveau.");
            }
        }
    }

    void demanderContinuerOuFacture(Scanner scanner, Personnage joueur, Voiture voiture) {
        System.out.println("\nSouhaitez-vous effectuer une autre réparation ou voir la facture ?");
        System.out.println("1 : Faire une autre réparation ? ");
        System.out.println("2 : Voir la facture et quitter le garage .");

        String choix = scanner.nextLine();

        if (choix.equals("1")) {
            return;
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

            if (!nouvelleCouleur.isEmpty() && nouvelleCouleur.matches("^[a-zA-Z]+$")){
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

    public void menuAchatVente(Personnage joueur) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.println("\n\t\t=== MENU TRANSACTION VÉHICULES ===\n");
            System.out.println("1 : Acheter un véhicule");
            System.out.println("2 : Vendre un véhicule");
            System.out.println("3 : Retourner au menu principal");
            System.out.print("\nFaites votre choix : ");
            String input = scanner.nextLine();
            int choixTransaction;

            try {
                choixTransaction = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrée non valide, veuillez entrer un nombre !");
                continue;
            }

            switch (choixTransaction) {
                case 1:
                    afficherVehicules(joueur);
                    break;

                case 2:
                    vendreVehicule(joueur);
                    break;

                case 3:
                    System.out.println("Retour au menu principal.");
                    continuer = false; // sort de la boucle et retour menu
                    break;

                default:
                    System.out.println("Choix non valide, retour au menu principal.");
                    break;
            }
        }
    }


    public void afficherVehicules(Personnage joueur) {
        // Affichage de la liste des véhicules du joueur
        System.out.println("\n=== Liste des véhicules disponibles pour " + joueur.getPseudo() + " ===");
        System.out.println("Sélectionnez une catégorie de véhicule à afficher : ");
        System.out.println("1 : Voiture");
        System.out.println("2 : Avion");
        System.out.println("3 : Camion");
        System.out.println("4 : Bateau");
        System.out.println("5 : Moto");
        System.out.println("6 : Retourner au menu précédent");

        Scanner scanner = new Scanner(System.in);
        int choixCategorie = scanner.nextInt();

        String categorie = "";
        switch (choixCategorie) {
            case 1:
                categorie = "VOITURE";
                break;
            case 2:
                categorie = "AVION";
                break;
            case 3:
                categorie = "CAMION";
                break;
            case 4:
                categorie = "BATEAU";
                break;
            case 5:
                categorie = "MOTO";
                break;
            case 6:
                System.out.println("\nRetour au menu précédent.");
                return; // Retour au menu précédent
            default:
                System.out.println("\nEntrée non valide. Veuillez sélectionner une catégorie valide.");
                return;
        }

        // Affichage des marques selon la catégorie choisie
        System.out.println("\n=== Marques disponibles pour la catégorie '" + categorie + "' ===");
        List<MarqueVehicules> marques = new ArrayList<>();

        // Filtrage des marques selon la catégorie et suppression de celles marquées comme non utilisables
        for (MarqueVehicules marque : MarqueVehicules.values()) {
            if (!marque.name().contains("NE_PAS_UTILISER")) {
                if (categorie.equals("VOITURE") && (marque == MarqueVehicules.DELOREAN || marque ==
                        MarqueVehicules.AUDI || marque == MarqueVehicules.FERRARI)) {
                    marques.add(marque);
                } else if (categorie.equals("AVION") && (marque == MarqueVehicules.AIRBUS || marque ==
                        MarqueVehicules.GUIMBAL || marque == MarqueVehicules.SOCATA)) {
                    marques.add(marque);
                } else if (categorie.equals("CAMION") && (marque == MarqueVehicules.MAN || marque ==
                        MarqueVehicules.IVECO || marque == MarqueVehicules.SCANIA)) {
                    marques.add(marque);
                } else if (categorie.equals("BATEAU") && (marque == MarqueVehicules.ACM || marque ==
                        MarqueVehicules.OCEA || marque == MarqueVehicules.PRESTIGE)) {
                    marques.add(marque);
                } else if (categorie.equals("MOTO") && (marque == MarqueVehicules.HARLEY || marque ==
                        MarqueVehicules.YAMAHA || marque == MarqueVehicules.DUCATI)) {
                    marques.add(marque);
                }
            }
        }

        if (marques.isEmpty()) {
            System.out.println("\nAucune marque disponible pour cette catégorie.");
            return;
        }

        // Affichage des marques disponibles
        for (int i = 0; i < marques.size(); i++) {
            System.out.println((i + 1) + ". " + marques.get(i));
        }

        // Choix de la marque
        System.out.print("\nSélectionnez la marque : ");
        int choixMarque = scanner.nextInt();
        if (choixMarque < 1 || choixMarque > marques.size()) {
            System.out.println("Sélection invalide. Retour au menu.");
            return;
        }

        MarqueVehicules marqueChoisie = marques.get(choixMarque - 1); // Ajuster l'index de départ à 1

        // Associations des modèles selon la marque choisie (directement dans la logique)
        List<ModeleVehicules> modeles = new ArrayList<>();
        if (marqueChoisie == MarqueVehicules.DELOREAN) {
            modeles.add(ModeleVehicules.BTTF1985);
            modeles.add(ModeleVehicules.MTLCA);
        } else if (marqueChoisie == MarqueVehicules.AUDI) {
            modeles.add(ModeleVehicules.SLPKNT);
            modeles.add(ModeleVehicules.IC9KLS);
        } else if (marqueChoisie == MarqueVehicules.FERRARI) {
            modeles.add(ModeleVehicules.IRNMADN);
            modeles.add(ModeleVehicules.OPTH);
        } else if (marqueChoisie == MarqueVehicules.AIRBUS) {
            modeles.add(ModeleVehicules.LECTRCCLLBY);
        } else if (marqueChoisie == MarqueVehicules.GUIMBAL) {
            modeles.add(ModeleVehicules.TITANIC);
        } else if (marqueChoisie == MarqueVehicules.SOCATA) {
            modeles.add(ModeleVehicules.BBMTL);
        } else if (marqueChoisie == MarqueVehicules.MAN) {
            modeles.add(ModeleVehicules.DRMTHTR);
        } else if (marqueChoisie == MarqueVehicules.IVECO) {
            modeles.add(ModeleVehicules.MTLCA);
        } else if (marqueChoisie == MarqueVehicules.SCANIA) {
            modeles.add(ModeleVehicules.SLPKNT);
        }

        if (modeles.isEmpty()) {
            System.out.println("Aucun modèle disponible pour cette marque.");
            return;
        }

        System.out.println("\n=== Modèles disponibles pour la marque " + marqueChoisie + " ===");
        for (int i = 0; i < modeles.size(); i++) {
            System.out.println((i + 1) + ". " + modeles.get(i));
        }

        // Choix du modèle
        System.out.print("\nSélectionnez le modèle : ");
        int choixModele = scanner.nextInt();
        if (choixModele < 1 || choixModele > modeles.size()) {
            System.out.println("Sélection invalide. Retour au menu.");
            return;
        }

        ModeleVehicules modeleChoisi = modeles.get(choixModele - 1); // Ajuster l'index

        // Affichage du prix aléatoire et des détails
        Random random = new Random();
        int prix = random.nextInt(51) + 50; // Génération du prix aléatoire entre 50 et 100
        System.out.println("\nVous avez choisi : " + marqueChoisie + " " + modeleChoisi);
        System.out.println("Prix : " + prix + " €");

        // Processus d'achat
        System.out.print("\nVoulez-vous acheter ce véhicule ? (O/N) : ");
        String choixAchat = scanner.next();
        if (choixAchat.equalsIgnoreCase("O") || choixAchat.equalsIgnoreCase("OUI")) {
            acheterVehicule(joueur, marqueChoisie, modeleChoisi, prix);
        } else {
            System.out.println("Retour au menu principal.");
        }
    }

    public void acheterVehicule(Personnage joueur, MarqueVehicules marque, ModeleVehicules modele, int prix) {
        // Processus d'achat avec le prix
        if (joueur.payer(joueur, this, prix)) {
            System.out.println("\nFélicitations ! Vous avez acheté le véhicule " + marque + " " + modele +
                    " pour " + prix + " €.");
            // Ajouter le véhicule à la liste du joueur (en créant une instance du véhicule)
            // Ajouter une logique de création de véhicule selon la marque et le modèle
            Vehicules vehiculeAchete = new Voiture(marque, modele, "Rouge", joueur);  //Exemple pour une voiture
            joueur.getVehicules().add(vehiculeAchete);  // Ajouter le véhicule à la liste du joueur
        } else {
            System.out.println("Vous n'avez pas assez de fonds pour acheter ce véhicule.");
        }
    }


    // Méthode pour afficher les véhicules du joueur
    public void afficherVehiculesASelectionner(Personnage joueur) {
        if (joueur.getVehicules().isEmpty()) {
            System.out.println("\nVous n'avez aucun véhicule à vendre.");
            return;
        }

        System.out.println("\n=== VENDRE VOTRE VÉHICULE ===");
        System.out.println("\nSélectionnez un de vos véhicules à vendre :");

        // Filtrer les véhicules pour ne traiter que les voitures
        int indexAffiche = 1;
        for (Object vehicule : joueur.getVehicules()) {
            if (vehicule instanceof Voiture) { // Vérifie si c'est une Voiture
                Voiture voiture = (Voiture) vehicule;
                System.out.println(indexAffiche + ": " + voiture.getMarque() + " " + voiture.getModele() +
                        " - État : " + voiture.getPointsDegats() + " %");
                indexAffiche++;
            }
        }

        if (indexAffiche == 1) {
            System.out.println("\nAucune voiture disponible à vendre.");
        }
    }

    // Méthode pour vendre un véhicule
    public void vendreVehicule(Personnage joueur) {
        Scanner scanner = new Scanner(System.in);

        afficherVehiculesASelectionner(joueur); // Afficher uniquement les voitures

        // Filtrer les voitures uniquement
        List<Voiture> voituresDuJoueur = new ArrayList<>();
        for (Object vehicule : joueur.getVehicules()) {
            if (vehicule instanceof Voiture) {
                voituresDuJoueur.add((Voiture) vehicule);
            }
        }

        if (voituresDuJoueur.isEmpty()) {
            return; // Si aucune voiture disponible, arrêter ici
        }

        System.out.print("\nChoisissez le véhicule à vendre : ");
        int choixVehicule = scanner.nextInt() - 1;

        // Vérification de la validité du choix
        if (choixVehicule >= 0 && choixVehicule < voituresDuJoueur.size()) {
            Voiture vehiculeChoisi = voituresDuJoueur.get(choixVehicule);

            // Calcul du prix de vente en fonction de l'état du véhicule
            int prixVente = vehiculeChoisi.getPointsDegats() > 90 ? 100 : 50;

            System.out.println("\nVous avez choisi de vendre le véhicule " + vehiculeChoisi.getMarque() +
                    " " + vehiculeChoisi.getModele() + ".");
            System.out.println("Prix proposé : " + prixVente + " €.");

            // Processus de vente
            joueur.crediter(prixVente); // Ajouter l'argent au joueur
            joueur.getVehicules().remove(vehiculeChoisi); // Retirer le véhicule du joueur

            // Ajouter le véhicule au stock du garagiste
            ajouterVehiculeAuGarage(vehiculeChoisi);

            System.out.println("\nVente effectuée avec succès ! Votre solde est maintenant de : " +
                    joueur.getArgent() + " €.");

        } else {
            System.out.println("Choix invalide. Aucune action effectuée.");
        }
    }

    // Méthode pour gérer les véhicules appartenant au garagiste
    private void ajouterVehiculeAuGarage(Voiture vehicule) {
        stockVehicule.add(vehicule); // Ajouter le véhicule à la liste de stock
        System.out.println("Le véhicule " + vehicule.getMarque() + " " + vehicule.getModele() +
                " est maintenant dans le stock du garagiste.");
    }

    // Méthode pour afficher les véhicules disponibles chez le garagiste
    public void afficherVehiculesEnStock() {
        if (stockVehicule.isEmpty()) {
            System.out.println("\nAucun véhicule disponible chez le garagiste.");
            return;
        }

        System.out.println("\n=== VÉHICULES DISPONIBLES CHEZ LE GARAGISTE ===");
        for (int i = 0; i < stockVehicule.size(); i++) {
            Voiture vehicule = stockVehicule.get(i);
            System.out.println((i + 1) + ": " + vehicule.getMarque() + " " + vehicule.getModele() +
                    " - État : " + vehicule.getPointsDegats() + " %");
        }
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

    public List<Voiture> getVehiculesEnVente() {
        return vehiculesEnVente;
    }

    public void setVehiculesEnVente(List<Voiture> vehiculesEnVente) {
        this.vehiculesEnVente = vehiculesEnVente;
    }
}


