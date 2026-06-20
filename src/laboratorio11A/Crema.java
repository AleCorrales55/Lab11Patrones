package laboratorio11A;

public class Crema extends Complemento {

    public Crema(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", Crema";
    }

    @Override
    public double costo() {
        if (getTamano() == Tamano.NORMAL) {
            return cafe.costo() + 0.10;
        } else if (getTamano() == Tamano.MEDIANO) {
            return cafe.costo() + 0.15;
        } else {
            return cafe.costo() + 0.20;
        }
    }
}