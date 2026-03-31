package restaurante.modelo;

public class ItemPedido {

    private Producto producto;
    private int cantidad;
    private int tamanio;

    public ItemPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;

    }
    public ItemPedido(Producto producto, int cantidad, int tamanio) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.tamanio = tamanio;

    }

    public double getSubtotal() {
        if(esBebida()){
            double precioTamanio = 1;
            if(tamanio == Bebida.MEDIANO){
                precioTamanio = 1.4;
            } else if (tamanio == Bebida.GRANDE) {
                precioTamanio = 1.7;
            }
            return producto.getPrecio() * cantidad * precioTamanio;
        }
        return producto.getPrecio() * cantidad;
    }

    public boolean esBebida() {
        return producto instanceof Bebida;
    }

    public boolean esPlato() {
        return producto instanceof Plato;
    }
}

