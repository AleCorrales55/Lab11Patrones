package laboratorio11A;

public class Soya extends Complemento {
    public Soya(Cafe cafe) {
     super (cafe);
    }
@Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", Soya";
    }
@Override
public double costo(){
if (getTamano() == Tamano.NORMAL){
    return cafe.costo() + 0.15;
}else if (getTamano() == Tamano.MEDIANO){
    return cafe.costo() + 0.20;
} else {
    return cafe.costo() + 0.25;
        }
    }
}