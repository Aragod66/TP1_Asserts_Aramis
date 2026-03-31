package restaurante.modelo;

public class Visa implements Tarjeta {
    public double aplicarDescuento(Pedido pedido) {
        double descuento = pedido.totalBebidas() * 0.03;
        return pedido.total() - descuento;
    }
}
