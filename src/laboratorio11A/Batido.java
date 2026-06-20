package laboratorio11A;

public class Batido extends Cafe {
    public Batido() {
        descripcion = "Cafe Batido";
    }

@Override
    public double costo() {
        switch (getTamano()) {
            case NORMAL:
                return 0.89;
            case MEDIANO:
                return 0.99;
            case GRANDE:
                return 1.09;
            default:
                return 0;
        }
    }
}
