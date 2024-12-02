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


    public Vehicules(MarqueVehicules marque, ModeleVehicules modele, String couleur, Personnage proprietaire){
        this.marque = marque.toString();
        this.modele = modele.toString();
        this.couleur = couleur;
        this.pointsDegats = 100;
        this.moteur = new Moteur(100);
        this.proprietaire = proprietaire;
    }

    public void conduire(Personnage joueur) {
        if (this.getPointsDegats() <= 0 || this.moteur.getPointDegats() <=0) {
            System.out.println("Impossible de conduire, ce véhicule est kaput");
        } else if (!this.getConducteur().isEmpty()) {
            System.out.println("Quelqu'un conduit déjà ce véhicule womp womp");
            Scanner scanner = new Scanner(System.in);
            System.out.println("Voulez-vous voler le véhicule ? O/N");
            String choix = scanner.nextLine();
            choix = choix.toUpperCase();
            if(choix.equals("O") || choix.equals("OUI")){
                this.conducteur.clear();
                this.conducteur.add(joueur);
                System.out.println("Fuyez avant de vous faire attraper");
            }
            else{
                System.out.println("T'es une bonne personne Martine !");
            }
        } else {
            this.conducteur.add(joueur);
            System.out.println(joueur.getPseudo() + " fait vroum vroum sur son véhicule heheCat");
        }
    }

    public void prendreDegats(int degats){
        this.setPointsDegats(this.getPointsDegats()-degats);
        this.moteur.setPointDegats(this.moteur.getPointDegats()-degats);
        if(this.getPointsDegats()<=0 || this.moteur.getPointDegats() <=0){
            this.conducteur.clear();
            System.out.println("Le véhicule n'est plus utilisable");
        }
    }

    public void sortirVehicule(Personnage joueur){
        if(!this.conducteur.contains(joueur)){
            System.out.println("Vous ne conduisez pas la voiture wtf");
        }
        else  {
            this.conducteur.remove(joueur);
            System.out.println("Vous êtes maintenant à pied, sac de bidoche !");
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
