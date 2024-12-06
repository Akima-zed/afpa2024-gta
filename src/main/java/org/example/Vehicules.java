package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class Vehicules {

    protected String marque;
    protected String modele;
    protected String couleur;
    protected int pointsDegats;
    protected Moteur moteur;
    protected Personnage proprietaire;
    protected List<Personnage> conducteur = new ArrayList<>(1);


    /**
     * Constructeur de notre véhicule
     * @param marque Quelle est la marque
     * @param modele Quel est le modèle
     * @param couleur Quelle couleur
     * @param proprietaire Qui l'a
     */
    public Vehicules(MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire){
        this.marque = marque.toString();
        this.modele = modele.toString();
        this.couleur = couleur;
        this.pointsDegats = 100;
        this.moteur = new Moteur(100);
        this.proprietaire = proprietaire;
    }

    /**
     * FOnction vide qui sert pour le menu plus tard, polymorphée dans Voiture
     */
    public void tomberEau(){

    }

    /**
     * Méthode qui affiche les méthodes disponibles pour les véhicules
     */
    public void afficherMethodes(){
        System.out.println("1. Afficher les informations du véhicule");
        System.out.println("2. Conduire");
        System.out.println("3. Sortir du véhicule");
        System.out.println("4. Back");
    }

    /**
     * Méthode pour conduire un véhicule (appelé par les voitures)
     * @param joueur Le joueur qui veut conduire
     */
    public void conduire(Personnage joueur) {
        // On vérifie si le véhicule ou le moteur est mort avant d'autoriser la conduite
        if (this.getPointsDegats() <= 0 || this.moteur.getPointDegats() <=0) {
            System.out.println("Impossible de conduire, ce véhicule est kaput");
        }
        //On vérifie si quelqu'un conduit déjà la voiture
        else if (!this.getConducteur().isEmpty()) {
            System.out.println("Quelqu'un conduit déjà ce véhicule womp womp");
            Scanner scanner = new Scanner(System.in);
            // Ça s'appelle pas Grand Theft Auto pour rien
            System.out.println("Voulez-vous voler le véhicule ? O/N");
            String choix = scanner.nextLine();
            choix = choix.toUpperCase();
            if(choix.equals("O") || choix.equals("OUI")){
                for (Personnage conducteur : this.getConducteur()) { //remettre l'ancien conducteur a qui on a volé
                    conducteur.setEnConduite(false); // le véhicule sans état de conduite
                }
                this.conducteur.clear();
                this.conducteur.add(joueur);
                joueur.setEnConduite(true);
                System.out.println("Fuyez avant de vous faire attraper");
                System.out.println("-------------------------------------------");

            }
            // Martine est effectivement une bonne personne
            else{
                System.out.println("T'es une bonne personne Martine !");
                System.out.println("-------------------------------------------");
            }
        }
        // Si la voiture est OK et que personne la conduit, insert funny GIF here
        else {
            this.conducteur.add(joueur);
            System.out.println(joueur.getPseudo() + " fait vroum vroum sur son véhicule heheCat");
            System.out.println("-------------------------------------------");
            joueur.setEnConduite(true);
        }
    }

    /**
     * Méthode qui fait prendre des dégâts au véhicule
     * @param degats Le nombre de dégâts reçus
     */
    public void prendreDegats(int degats){
        if (degats < 0) {
            System.out.println("Les dégâts ne peuvent pas être négatifs.");
            return; // Sortir sans rien faire
        }
        int nouveauxPointsDegats = this.getPointsDegats() - degats;
        int nouveauxPointsMoteur = this.moteur.getPointDegats() - degats;

        this.setPointsDegats(this.getPointsDegats()-degats);
        this.moteur.setPointDegats(this.moteur.getPointDegats()-degats);
        // Si le véhicule ou le moteur atteint 0HP, on sort le conducteur
        if(this.getPointsDegats()<=0 || this.moteur.getPointDegats() <=0){
            this.conducteur.clear();
            System.out.println("Le véhicule n'est plus utilisable");
            System.out.println("-------------------------------------------");

        }
    }

    /**
     * Méthode qui affiche la marque, modèle, couleur et propriétaire du véhicule (pas le conducteur)
     */
    public void afficherVehicule(){
        System.out.println("Ce super " +this.getMarque()+ " - "+this.getModele()+" - "+this.getCouleur()+" appartient" +
                " à " +this.proprietaire.getPseudo());
        System.out.println("-------------------------------------------");
    }

    /**
     * Pareil que Afficher Véhicule mais nous donne juste les infos dans flavor text
     */
    public void afficherInfosVehicule(){
        System.out.println(this.getMarque() + " - "+this.getModele()+" - "+this.getCouleur());
    }

    /**
     * Méthode pour sortir de sa voiture. Voilà. C'est tout.
     * @param joueur
     */
    public void sortirVehicule(Personnage joueur){
        if(!this.conducteur.contains(joueur)){
            System.out.println("Vous ne conduisez pas la voiture wtf");
            System.out.println("-------------------------------------------");
        }
        else  {
            this.conducteur.remove(joueur);
            System.out.println("Vous êtes maintenant à pied, sac de bidoche !");
            System.out.println("-------------------------------------------");
            joueur.setEnConduite(false);
        }
    }

    public Personnage getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Personnage proprietaire) {
        this.proprietaire = proprietaire;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public int getPointsDegats() {
        return pointsDegats;
    }

    public void setPointsDegats(int pointsDegats) {
        this.pointsDegats = pointsDegats;
    }

    public List<Personnage> getConducteur() {
        return conducteur;
    }

    public void setConducteur(List<Personnage> conducteur) {
        this.conducteur = conducteur;
    }
}
