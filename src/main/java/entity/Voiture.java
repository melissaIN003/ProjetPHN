package entity;

public class Voiture extends Vehicule implements Detaillant {


    public Voiture(int id, String marque, String modele, int annee, double kilometrage,  boolean disponible) {
        super(id, marque, modele, annee, kilometrage, disponible);
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.kilometrage = kilometrage;
        this.disponible = disponible;
    }

    @Override
    public void afficherInfo() {
        System.out.println("ID: " + id + ", " + marque + " " + modele +
                " (" + annee + "), " + kilometrage + " km, Disponible: " + disponible);
    }
}