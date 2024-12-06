package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * La classe Garagiste représente un personnage spécialisé dans les réparations de véhicules dans un garage.
 * Elle étend la classe Personnage et implémente l'interface Metiers.
 */
public class Garagiste extends Personnage implements Metiers {

    // Attributs
    private String[] competence; // Liste des compétences disponibles
    private Voiture voitureEnCours; // Voiture en cours de réparation
    private int idCompetenceEnCours; // Compétence en cours
    private List<String> detailReparations; // Liste des détails des réparations effectuées
    private int totalFacture; // Montant total de la facture
    private List<Voiture> vehiculesEnVente ; // Liste des véhicules disponibles à la vente
    private List<Voiture> stockVehiculeOccasion = new ArrayList<>();// véhicules disponibles chez le garagiste

    /**
     * Constructeur de la classe Garagiste.
     * Initialise un garagiste avec un pseudo, des caractéristiques physiques, et une liste de véhicules en vente.
     *
     * @param pseudo le pseudo du garagiste.
     * @param longueurCheveux la longueur des cheveux du garagiste.
     * @param taille la taille du garagiste.
     * @param sexe le sexe du garagiste.
     * @param vehiculesEnVente la liste des véhicules en vente.
     */
    public Garagiste(String pseudo, int longueurCheveux, int taille, String sexe, List<Voiture> vehiculesEnVente) {
        super(pseudo, longueurCheveux, taille, sexe);
    }

    /**
     * Constructeur de la classe Garagiste.
     * Initialise un garagiste avec un pseudo, des caractéristiques physiques, mais sans véhicules en vente.
     *
     * @param pseudo le pseudo du garagiste.
     * @param longueurCheveux la longueur des cheveux du garagiste.
     * @param taille la taille du garagiste.
     * @param sexe le sexe du garagiste.
     */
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
         stockVehiculeOccasion = new ArrayList<>();
    }

    /**
     * Liste les compétences disponibles du garagiste.
     * Affiche les options d'actions que le joueur peut choisir.
     */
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

    /**
     * Affiche le menu principal du garage et gère les choix de tâches du joueur.
     *
     * @param joueur le joueur qui souhaite utiliser les services du garagiste.
     * @param voiture la voiture à réparer.
     */
    public void menu(Personnage joueur, Voiture voiture) {
        Scanner scanner = new Scanner(System.in);
        boolean quitter = false;

        System.out.println("\n\t\t=== BIENVENUE DANS LE GARAGE GTA ===");
        System.out.println("\nBonjour "+joueur.getPseudo()+" ! "+this.getPseudo()+" sera votre garagiste aujourd'hui.");

        this.voitureEnCours = voiture;// j'attribut la voiture du joueur a la voiture en cours
        System.out.println("\nVous êtes venu avec votre  : " + voiture.getMarque() + " " + voiture.getModele() +
                " (" + voiture.getCouleur() + ").");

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

    /**
     * Demande au joueur s'il souhaite effectuer une autre réparation ou voir la facture.
     *
     * @param scanner le scanner pour lire les entrées de l'utilisateur.
     * @param joueur le joueur qui a déposé la voiture.
     * @param voiture la voiture à réparer.
     */
    void demanderContinuerOuFacture(Scanner scanner, Personnage joueur, Voiture voiture) { //test scanner en parametre
        System.out.println("\nSouhaitez-vous effectuer une autre réparation ou voir la facture ?");
        System.out.println("1 : Revenir au menu garage. ");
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

    /**
     * Effectue le travail de réparation sur la voiture en fonction de la compétence choisie.
     *
     * @param idCompetence l'identifiant de la compétence à effectuer.
     * @param client le client qui a déposé la voiture.
     * @param voiture la voiture à réparer.
     */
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

    /**
     * Répare la carrosserie du véhicule.
     *
     * @param client le client qui a déposé la voiture.
     * @param voiture la voiture à réparer.
     */
    public void reparerCarrosserie(Personnage client, Voiture voiture) {
        System.out.println("\n" + this.getPseudo() + " travaille sur votre : " + voiture.getMarque() +
                " " + voiture.getModele());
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

    /**
     * Répare le moteur du véhicule.
     *
     * @param client le client qui a déposé la voiture.
     * @param voiture la voiture à réparer.
     */
    public void reparerLeMoteur(Personnage client, Voiture voiture) {
        System.out.println("\n" + this.getPseudo() + " travaille sur votre : " + voiture.getMarque() +
                " " + voiture.getModele());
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

    /**
     * Peint le véhicule dans une nouvelle couleur.
     *
     * @param client le client qui a déposé la voiture.
     * @param voiture la voiture à repeindre.
     */
    public void repeindreLeVehicule(Personnage client, Voiture voiture) {
        // Affichage de la voiture en cours de réparation
        System.out.println("\n" + this.getPseudo() + " travaille sur votre : " + voiture.getMarque() +
                " " + voiture.getModele());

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

    /**
     * Affiche la facture pour les réparations effectuées et le montant total.
     */
    @Override
    public void facturerClient() {
        if (voitureEnCours == null || idCompetenceEnCours == -1) {
            System.out.println("Aucune réparation effectuée. Rien à facturer.");
            return;
        }

        System.out.println("\n======== FACTURE ========\n");
        System.out.println( "Véhicule : " +voitureEnCours.getMarque() + " - " +voitureEnCours.getModele() +" ( " +
                voitureEnCours.getCouleur() + ")" );
        for (String reparation : detailReparations) {
            System.out.println(reparation);
        }
        System.out.println("\t\tTOTAL : " + totalFacture + " €.");

        // réinitialisation des données
        voitureEnCours = null;
        idCompetenceEnCours = -1;
        detailReparations.clear();
        totalFacture = 0;
    }

    /**
     * Affiche le menu d'achat et de vente de véhicules et gère les choix du joueur.
     * @param joueur Le joueur qui effectue l'achat ou la vente.
     */
    public void menuAchatVente(Personnage joueur) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.println("\n\t\t=== MENU TRANSACTION VÉHICULES ===\n");
            System.out.println("1 : Acheter un véhicule");
            System.out.println("2 : Vendre un véhicule");
            System.out.println("3 : Acheter un véhicule d'occasion");
            System.out.println("4 : Retourner au menu principal");
            System.out.print("\nFaites votre choix : ");
            String input = scanner.nextLine();
            int choixTransaction;

            try {
                choixTransaction = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrée non valide, veuillez entrer un CHIFFRE !");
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
                    acheterVehiculeOccasion(joueur);
                    break;

                case 4:
                    System.out.println("Retour au menu principal.");
                    continuer = false; // sort de la boucle et retour menu
                    break;

                default:
                    System.out.println("Choix non valide, retour au menu principal.");
                    break;
            }
        }
    }


    /**
     * Affiche les véhicules disponibles pour un joueur et permet de sélectionner une catégorie pour filtrer les véhicules.
     * @param joueur Le joueur pour lequel afficher les véhicules.
     */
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
            System.out.println("Entrée non valide, veuillez entrer un CHIFFRE !");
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
            System.out.println("Entrée non valide, veuillez entrer un CHIFFRE !");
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
            if (joueur.getArgent() >= prix) {
                // Création d'un véhicule
                Voiture nouveauVehicule = new Voiture(marqueChoisie, modeleChoisi,"Rouge",joueur);

                // Ajouter au garage du joueur
                joueur.getVehicules().add(nouveauVehicule);
                joueur.setArgent(joueur.getArgent() - prix); // Déduire le montant
                System.out.println("\nFélicitations ! Vous avez acheté un " + marqueChoisie + " " + modeleChoisi +
                        " pour " + prix + " €. Solde restant : " + joueur.getArgent() + " €.");
            } else {
                System.out.println("\nVous n'avez pas assez d'argent pour acheter ce véhicule.");
            }
        } else {
            System.out.println("Retour au menu principal.");
        }
    }

    /**
     * Permet au joueur de vendre un de ses véhicules.
     * Le véhicule choisi est retiré de la liste des véhicules du joueur et ajouté au stock d'occasion du garagiste.
     *
     * @param joueur Le personnage joueur qui effectue la vente.
     */
    public void vendreVehicule(Personnage joueur) {
        Scanner scanner = new Scanner(System.in);

        // Vérifier si le joueur possède des véhicules
        if (joueur.getVehicules().isEmpty()) {
            System.out.println("\nVous n'avez pas de véhicule à vendre.");
            return; // Si aucun véhicule n'est en possession, retourner ici
        }

        // Afficher les véhicules possédés par le joueur
        System.out.println("\n=== VOS VEHICULES ===");
        for (int i = 0; i < joueur.getVehicules().size(); i++) {
            Vehicules vehicule = joueur.getVehicules().get(i);
            System.out.println((i + 1) + " : Marque: " + vehicule.getMarque() +
                    " | Modèle: " + vehicule.getModele() +
                    " | Points de dégâts: " + vehicule.getPointsDegats());
        }

        // Demander au joueur de choisir un véhicule à vendre
        System.out.print("\nChoisissez le véhicule à vendre : ");
        int choixVehicule;
        try {
            choixVehicule = Integer.parseInt(scanner.nextLine()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("\nEntrée non valide, veuillez entrer un CHIFFRE !");
            return;
        }

        // Vérification de la validité du choix
        if (choixVehicule >= 0 && choixVehicule < joueur.getVehicules().size()) {
            Vehicules vehiculeChoisi = joueur.getVehicules().get(choixVehicule);

            // Calcul du prix de vente selon les dégâts du véhicule
            int prixVente = vehiculeChoisi.getPointsDegats() > 90 ? 100 : 50;
            System.out.println("\nVous avez choisi de vendre : " + vehiculeChoisi.getMarque() + " " + vehiculeChoisi.getModele());
            System.out.println("Prix proposé pour la vente : " + prixVente + " €.");

            // Demander confirmation pour vendre le véhicule
            System.out.print("Voulez-vous vendre ce véhicule ? (O/N) : ");
            String reponse = scanner.nextLine().toUpperCase();

            if (reponse.equals("O")) {
                // Ajouter le montant au joueur et retirer le véhicule
                joueur.crediter(prixVente);
                joueur.getVehicules().remove(choixVehicule);

                // Ajouter le véhicule au stock d'occasion
                ajouterVehiculeAuGarageOccasion(vehiculeChoisi);

                System.out.println("\nVente effectuée ! Votre solde est maintenant de : " + joueur.getArgent() + " €.");
            } else if (reponse.equals("N")) {
                System.out.println("\nVente annulée. Retour au menu principal.");
            } else {
                System.out.println("\nRéponse invalide. Retour au menu principal.");
            }
        } else {
            System.out.println("\nChoix invalide. Aucun véhicule vendu.");
        }
    }

    /**
     * Ajoute un véhicule au stock d'occasion du garagiste.
     *
     * @param vehicule Le véhicule à ajouter au stock.
     */
    void ajouterVehiculeAuGarageOccasion(Vehicules vehicule) {
        stockVehiculeOccasion.add((Voiture) vehicule); // Ajouter le véhicule au stock d'occasion du garagiste
        System.out.println("Le véhicule " + vehicule.getMarque() + " " + vehicule.getModele() + " est maintenant dans" +
                " le stock d'occasion du garagiste.");
    }

    /**
     * Permet au joueur d'acheter un véhicule d'occasion.
     * Vérifie la disponibilité du véhicule et si le joueur a suffisamment d'argent.
     *
     * @param joueur Le personnage joueur qui effectue l'achat.
     */
    public void acheterVehiculeOccasion(Personnage joueur) {
        Scanner scanner = new Scanner(System.in);

        // Vérifier si le stock est vide
        if (stockVehiculeOccasion.isEmpty()) {
            System.out.println("\nLe stock des véhicules d'occasion est vide. Retour au menu d'achat-vente.\n");
            return; // Sortir de la méthode pour revenir au menu principal
        }

        afficherVehiculesEnStock();
        System.out.println(" \n Choisissez le véhicule d'occasion que vous voulez acheter : ");
        int choixVehicule = scanner.nextInt() - 1;

        if (choixVehicule >= 0 && choixVehicule < stockVehiculeOccasion.size()) {
            Voiture vehiculeChoisi = stockVehiculeOccasion.get(choixVehicule);

            // Vérifier si le véhicule appartient déjà à un autre propriétaire
            if (vehiculeChoisi.getProprietaire() != null && vehiculeChoisi.getProprietaire() != joueur) {
                System.out.println("\nCette voiture appartient déjà à un autre joueur. Vous ne pouvez pas l'acheter.");
                return;
            }

            // Calculer le prix en fonction du pourcentage de dégâts
            int prixOccasion;
            int pointsDegats = vehiculeChoisi.getPointsDegats();

            if (pointsDegats > 90) {
                prixOccasion = 100; // Très dégradé
            } else if (pointsDegats > 50) {
                prixOccasion = 75; // Moyennement dégradé
            } else {
                prixOccasion = 50; // Peu dégradé
            }

            // Vérifier si le joueur a assez d'argent
            if (joueur.getArgent() >= prixOccasion) {
                // Le joueur peut acheter le véhicule
                joueur.getVehicules().add(vehiculeChoisi); // Ajouter à la liste du joueur
                vehiculeChoisi.setProprietaire(joueur);    // Définir le joueur comme propriétaire
                joueur.setArgent(joueur.getArgent() - prixOccasion); // Débiter le prix

                // Retirer le véhicule du stock du garagiste
                stockVehiculeOccasion.remove(choixVehicule);

                System.out.println("\nFélicitations ! Vous avez acheté la voiture " + vehiculeChoisi.getMarque() +
                        " " + vehiculeChoisi.getModele() + " pour " + prixOccasion + " €.");
                System.out.println("Votre solde restant est de : " + joueur.getArgent() + " €.");
            } else {
                System.out.println("\nVous n'avez pas assez d'argent pour acheter ce véhicule.");
            }
        } else {
            System.out.println("\nChoix invalide. Aucun véhicule acheté.");
        }
    }

    /**
     * Permet au joueur d'acheter un véhicule neuf.
     * Affiche les véhicules en stock et vérifie si le joueur peut se permettre d'acheter le véhicule choisi.
     *
     * @param joueur Le personnage joueur qui effectue l'achat.
     */
    public void acheterVehicule(Personnage joueur) {
        Scanner scanner = new Scanner(System.in);

        afficherVehiculesEnStock(); // Afficher les véhicules disponibles en stock

        // Demander au joueur de choisir un véhicule à acheter
        System.out.print("\nChoisissez le véhicule à acheter : ");
        int choixVehicule = scanner.nextInt() - 1;

        if (choixVehicule >= 0 && choixVehicule < stockVehiculeOccasion.size()) {
            Voiture vehiculeChoisi = stockVehiculeOccasion.get(choixVehicule);

            // Vérifier si la voiture a déjà un propriétaire
            if (vehiculeChoisi.getProprietaire() != null) {
                System.out.println("\nCette voiture appartient déjà à un autre joueur. Vous ne pouvez pas l'acheter.");
                return;
            }

            int prix = vehiculeChoisi.getPointsDegats() > 90 ? 100 : 50; // Exemple de prix basé sur l'état du véhicule

            if (joueur.getArgent() >= prix) {
                // Le joueur a assez d'argent, procéder à l'achat
                joueur.getVehicules().add(vehiculeChoisi); // Ajouter le véhicule à la liste du joueur
                vehiculeChoisi.setProprietaire(joueur);    // Définir le joueur comme propriétaire
                joueur.payer(joueur, this, prix);         // Débiter le montant de l'achat

                System.out.println("\nFélicitations ! Vous venez d'acheter la voiture " + vehiculeChoisi.getMarque() +
                        " " + vehiculeChoisi.getModele() + ". Vous avez payé " + prix + " €.");
                System.out.println("Votre solde actuel est de : " + joueur.getArgent() + " €.");
            } else {
                System.out.println("\nVous n'avez pas assez d'argent pour acheter ce véhicule.");
            }
        } else {
            System.out.println("\nChoix invalide. Aucun véhicule acheté.");
        }
    }

    /**
     * Affiche tous les véhicules disponibles en stock, avec leur prix et leur état.
     */
    public void afficherVehiculesEnStock() {
        System.out.println("=== VEHICULES DISPONIBLES EN STOCK ===");
        for (int i = 0; i < stockVehiculeOccasion.size(); i++) {
            Voiture vehicule = stockVehiculeOccasion.get(i);

            // Calculer le prix selon l'état du véhicule
            int prixOccasion = vehicule.getPointsDegats() > 90 ? 100 : 50;

            // Indiquer si le véhicule a déjà un propriétaire
            String etatProprietaire = (vehicule.getProprietaire() == null) ? "Disponible" :
                    "Déjà acheté par " + vehicule.getProprietaire().getPseudo();

            System.out.println((i + 1) + " : Marque: " + vehicule.getMarque() +
                    " | Modèle: " + vehicule.getModele() +
                    " | Prix: " + prixOccasion + " €" +
                    " | État: " + etatProprietaire);
        }
    }

    public List<Voiture> getStockVehiculeOccasion() {
        return stockVehiculeOccasion;
    }

    public void setStockVehiculeOccasion(List<Voiture> stockVehiculeOccasion) {
        this.stockVehiculeOccasion = stockVehiculeOccasion;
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


