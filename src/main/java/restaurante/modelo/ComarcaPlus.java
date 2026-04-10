package restaurante.modelo;

public class ComarcaPlus implements Tarjeta {
    public double aplicarDescuento(Pedido pedido) {
        return pedido.total() * 0.98;
    }
}
