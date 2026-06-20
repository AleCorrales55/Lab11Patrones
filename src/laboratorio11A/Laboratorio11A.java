package laboratorio11A;

import laboratorio11A.Cafe;
import laboratorio11A.Crema;
import laboratorio11A.Moca;
import laboratorio11A.Soya;
import laboratorio11A.Tamano;

public class Laboratorio11A {

    public static void main(String[] args) {
        System.out.println("BIENVENIDO A CAFETERIA NEGRITO");
        System.out.println();

        Cafe cafe1 = new Expreso();
        cafe1.setTamano(Tamano.GRANDE);

        System.out.println("Pedido 1");
        System.out.println("Su orden: " + cafe1.getDescripcion());
        System.out.println("Tamaño: " + cafe1.getTamano());
        System.out.printf("Total: $ %.2f%n", cafe1.costo());

        System.out.println();

        Cafe cafe2 = new TostadoNegro();
        cafe2.setTamano(Tamano.NORMAL);
        cafe2 = new Moca(cafe2);
        cafe2 = new Crema(cafe2);

        System.out.println("Pedido 2");
        System.out.println("Su orden: " + cafe2.getDescripcion());
        System.out.println("Tamaño: " + cafe2.getTamano());
        System.out.printf("Total: $ %.2f%n", cafe2.costo());

        System.out.println();

        Cafe cafe3 = new Batido();
        cafe3.setTamano(Tamano.GRANDE);
        cafe3 = new Soya(cafe3);
        cafe3 = new Moca(cafe3);
        cafe3 = new Moca(cafe3);
        cafe3 = new Crema(cafe3);

        System.out.println("Pedido 3");
        System.out.println("Su orden: " + cafe3.getDescripcion());
        System.out.println("Tamaño: " + cafe3.getTamano());
        System.out.printf("Total: $ %.2f%n", cafe3.costo());

        System.out.println();

        Cafe cafe4 = new Descafeinado();
        cafe4.setTamano(Tamano.MEDIANO);
        cafe4 = new Leche(cafe4);
        cafe4 = new Moca(cafe4);
        cafe4 = new Crema(cafe4);
        cafe4 = new Soya(cafe4);

        System.out.println("Pedido 4");
        System.out.println("Su orden: " + cafe4.getDescripcion());
        System.out.println("Tamaño: " + cafe4.getTamano());
        System.out.printf("Total: $ %.2f%n", cafe4.costo());
    }
}