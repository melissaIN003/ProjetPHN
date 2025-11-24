package entity;

public class Camion extends Vehicule implements Detaillant {


    public Camion(int id, String marque, String modele, int annee, double kilometrage, boolean disponible) {
        super(id, marque, modele, annee, kilometrage, disponible);

    }

    @Override
    public void afficherInfo() {
        System.out.println("ID: " + id + ", " + marque + " " + modele +
                " (" + annee + "), " + kilometrage + " km, Disponible: " + disponible);
    }
}