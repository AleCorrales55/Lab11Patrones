package laboratorio11A;

public class Descafeinado extends Cafe {
    public Descafeinado() {
        descripcion = "Cafe Descafeinado";
    }

@Override
    public double costo() {
        switch (getTamano()) {
            case NORMAL:
                return 1.05;
            case MEDIANO:
                return 1.15;
            case GRANDE:
                return 1.25;
            default:
                return 0;
        }
    }
}
