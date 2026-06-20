package laboratorio11A;

public class Moca extends Complemento {
    public Moca(Cafe cafe) {
     super (cafe);
    }
@Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", Moca";
    }

@Override
    public double costo() {
        if (getTamano() == Tamano.NORMAL) {
            return cafe.costo() + 0.20;
        } else if (getTamano() == Tamano.MEDIANO) {
            return cafe.costo() + 0.25;
        } else {
            return cafe.costo() + 0.30;
        }
    }
}