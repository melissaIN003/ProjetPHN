import entity.Camion;
import entity.Moto;
import entity.Velo;
import entity.Voiture;

public class Main {
    public static void main(String[] args) {
    Voiture V = new Voiture(1, "TTT", "DD", 1997, 250, true);
    Camion C = new Camion(2, "TTT", "DD", 1998, 200, true);
    Moto M = new Moto(3, "TTT", "DD", 1997, 250, true);
    Velo Velo = new Velo(4, "SSS", "ERZ", 2000, 230, false);

    V.afficherInfo();
    C.afficherInfo();

    }

}






