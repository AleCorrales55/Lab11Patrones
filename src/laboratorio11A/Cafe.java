package laboratorio11A;

public abstract class Cafe {
    
    protected String descripcion = "Café desconocido";
    protected Tamano tamano = Tamano.NORMAL;

    public String getDescripcion() {
        return descripcion;
    }

    public Tamano getTamano() {
        return tamano;
    }

    public void setTamano(Tamano tamano) {
        this.tamano = tamano;
    }
    
    public abstract double costo();
}