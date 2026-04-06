package restaurante.modelo;

public class ItemPedido {

    private Producto producto;
    private int cantidad;
    private int tamanio;

    public ItemPedido(Producto producto, int cantidad) {
        //llamo al otro constructor
        this(producto, cantidad, 1);
    }

    public ItemPedido(Producto producto, int cantidad, int tamanio) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.tamanio = tamanio;
    }

    public double getSubtotal() {
        return producto.calcularSubtotal(cantidad, tamanio);
    }
}

