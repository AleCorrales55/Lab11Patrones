package laboratorio11A;

public class Expreso extends Cafe {
    public Expreso() {
        descripcion = "Cafe Expreso";
    }

@Override
    public double costo() {
        switch (getTamano()) {
            case NORMAL:
                return 1.99;
            case MEDIANO:
                return 2.09;
            case GRANDE:
                return 2.15;
            default:
                return 0;
        }
    }
}