package restaurante.modelo;

public class Bebida extends Producto {
    public static int CHICO = 0;
    public static int MEDIANO = 1;
    public static int GRANDE = 2;

    public Bebida(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}
