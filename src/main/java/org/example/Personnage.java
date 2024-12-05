package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Personnage {
    private String pseudo;
    private String sexe;
    private int taille;
    private int longueurCheveux;
    private int argent;
    private int degatsPhysiques;
    private int pointsVie;
    protected boolean enConduite;
    protected List<Vetement> vetements = new ArrayList<>();
    protected List<Vehicules> vehicules = new ArrayList<>();

    /**
     * Constructeur de nos personnages (joueurs et/ou PNJs)
     * @param pseudo Nom du personnage
     * @param longueurCheveux Longueur des cheveux
     * @param taille Taille du perso
     * @param sexe Son genre
     */
    public Personnage(String pseudo, int longueurCheveux, int taille, String sexe) {
        this.pseudo = pseudo;
        this.longueurCheveux = longueurCheveux;
        this.taille = taille;
        this.sexe = sexe;
        this.argent = 200;
        this.degatsPhysiques = 10;
        this.pointsVie = 150;
        this.enConduite = false;
    }

    /**
     * Menu pour afficher les infos de notre personnage
     */
    public void afficherPersonnage(){
        System.out.println("Résumé de "+ this.getPseudo() +" : ");
        System.out.println("\nLongueur de cheveux : "+ this.getLongueurCheveux()+"cm;");
        System.out.println("Taille : "+ this.getTaille()+"cm;");
        System.out.println("Genre : "+ this.getSexe()+";");
        System.out.println("Argent disponible : "+this.getArgent()+"€;");
        System.out.println("Points de vie : "+this.getPointsVie()+";");
        System.out.println("\nAppuyez sur Entrée pour retourner au menu !");
        Scanner scanner = new Scanner(System.in);
        String retourMenu = scanner.nextLine();
    }


    /**
     * Méthode pour payer quelque chose à quelqu'un
     * @param crediteur Le personnage qui va payer
     * @param cible Le personnage qui va être payé
     * @param somme La somme demandée
     * @return Retourne un booléen pour être utilisé chez les pros
     */
    public boolean payer(Personnage crediteur, Personnage cible, int somme){
        if(crediteur.getArgent()<somme){
            System.out.println("Tu peux pas payer, t'es à sec Michel !");
            return false;
        }
        else{
            crediteur.setArgent(crediteur.getArgent()-somme);
            cible.crediter(somme);
            return true;
        }
    }

    /**
     * Méthode qui crédite la personne
     * @param somme Arjon
     */
    public void crediter(int somme){
        this.setArgent(this.getArgent()+somme);
    }

    /**
     * Si les voitures ont des PVs...
     * @param degats Les dégâts infligés
     * @param cibleHumaine La cible si humaine
     * @param cibleVehiculaire La cible si c'est un Transformers
     */
    public void attaquer(int degats, Personnage cibleHumaine, Vehicules cibleVehiculaire){
        if(cibleHumaine == null && cibleVehiculaire == null){
            System.out.println("Frérot tu veux attaquer qui ? Seppuku ??????");
            System.out.println("Votre intelligence descend de 5 points");
        } else if (cibleHumaine == null) {
            this.attaquerVehicule(degats, cibleVehiculaire);
        }
        else {
            this.attaquerPersonne(degats, cibleHumaine);
        }
    }

    /**
     * Méthode si on attaque un humain
     * @param degats Les dégâts infligés
     * @param cible La cible qui va prendre une raclée
     */
    public void attaquerPersonne(int degats, Personnage cible){
        cible.setPointsVie(cible.getPointsVie()-degats);
    }

    /**
     * Méthode si on attaque Flash McQueen
     * @param degats Les dégâts infligés
     * @param cible Pauvre Flash...
     */
    public void attaquerVehicule(int degats, Vehicules cible){
        cible.prendreDegats(degats);
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    public int getLongueurCheveux() {
        return longueurCheveux;
    }

    public void setLongueurCheveux(int longueurCheveux) {
        this.longueurCheveux = longueurCheveux;
    }

    public int getArgent() {
        return argent;
    }

    public void setArgent(int argent) {
        this.argent = argent;
    }

    public int getDegatsPhysiques() {
        return degatsPhysiques;
    }

    public void setDegatsPhysiques(int degatsPhysiques) {
        this.degatsPhysiques = degatsPhysiques;
    }

    public int getPointsVie() {
        return pointsVie;
    }

    public void setPointsVie(int pointsVie) {
        this.pointsVie = pointsVie;
    }

    public List<Vetement> getVetements() {
        return vetements;
    }

    public void setVetements(List<Vetement> vetements) {
        this.vetements = vetements;
    }

    public List<Vehicules> getVehicules() {
        return vehicules;
    }

    public void setVehicules(List<Vehicules> vehicules) {
        this.vehicules = vehicules;

    }

    public boolean isEnConduite() {
        return enConduite;
    }

    public void setEnConduite(boolean enConduite) {
        this.enConduite = enConduite;
    }
}
