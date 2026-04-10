package restaurante.modelo;

public class TarjetaViedma implements Tarjeta {
    public double aplicarDescuento(Pedido pedido){
        return pedido.total();
    }
}
