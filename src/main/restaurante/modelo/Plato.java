package restaurante.modelo;

public class Plato extends Producto {

    public Plato(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double calcularSubtotal(int cantidad, int tamanio) {
        return precio * cantidad;
    }
}