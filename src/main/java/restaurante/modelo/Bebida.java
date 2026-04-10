package restaurante.modelo;

public class Bebida extends Producto {

    public static final int CHICO = 1;
    public static final int MEDIANO = 2;
    public static final int GRANDE = 3;

    public Bebida(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double subtotalBebida(int cantidad, int tamanio) {
        double multiplicador = switch (tamanio) {
            case MEDIANO -> 1.4;
            case GRANDE -> 1.7;
            default -> 1;
        };


        return precio * cantidad * multiplicador;
    }

}
