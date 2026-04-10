package restaurante.modelo;

public class Mastercard implements Tarjeta {
    public double aplicarDescuento(Pedido pedido) {
        double descuento = pedido.totalPlatos() * 0.02;
        return pedido.total() - descuento;
    }
}
