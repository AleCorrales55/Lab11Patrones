package laboratorio11A;

public abstract class Complemento extends Cafe {

    protected Cafe cafe;

    public Complemento(Cafe cafe) {
        this.cafe = cafe;
    }

    @Override
    public Tamano getTamano() {
        return cafe.getTamano();
    }

    @Override
    public void setTamano(Tamano tamano) {
        cafe.setTamano(tamano);
    }

    @Override
    public abstract String getDescripcion();
}