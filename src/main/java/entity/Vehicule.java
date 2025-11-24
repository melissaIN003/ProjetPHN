package entity;

public abstract class Vehicule {
    protected int id;
    protected String marque;
    protected String modele;
    protected int annee;
    protected double kilometrage;
    protected boolean disponible;

    public Vehicule(int id, String marque, String modele, int annee, double kilometrage, boolean disponible) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.kilometrage = kilometrage;
        this.disponible = false;
    }

    public Vehicule() {
    }

    public void setId(int id){
        this.id = id;
    }

    public void setMarque(String marque){
        this.marque = marque;
    }

    public void setModele(String modele){
        this.modele = modele;
    }

    public void setAnnee(int annee){
        this.annee = annee;
    }

    public void setKilometrage(double kilometrage){
        this.kilometrage = kilometrage;
    }

    public double getKilometrage(){
        return this.kilometrage;
    }

    public int getAnnee(){
        return this.annee;
    }

    public String getModele(){
        return this.modele;
    }

    public String getMarque(){
        return this.marque;
    }

    public boolean getDisponible(){
        return this.disponible;
    }

    public int getId() {
        return id;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
