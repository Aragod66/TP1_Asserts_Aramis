package restaurante.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Pedido {
    private List<ItemPedido> items = new ArrayList<>();
    private boolean confirmado = false;
    public static String PEDIDO_CONFIRMADO = "Pedido ya confirmado";
    public static String PEDIDO_VACIO = "Pedido sin ninguna compra"; //

    public void agregarPlato(Producto producto, int cantidad) {
        if (confirmado) {
            throw new IllegalStateException(PEDIDO_CONFIRMADO);
        }
        items.add(new ItemPedido(producto,cantidad));
    }

    public void agregarBebida(Producto producto, int cantidad, int tamanio) {
        if (confirmado) {
            throw new IllegalStateException(PEDIDO_CONFIRMADO);
        }
        items.add(new ItemPedido(producto, cantidad, tamanio));
    }

    public void confirmar() {
        if (total() == 0){
            throw new IllegalArgumentException(PEDIDO_VACIO);
        }
        confirmado = true;
    }

    private double totalPor(Function<ItemPedido, Double> criterio) {
        return items.stream()
                .map(criterio)
                .mapToDouble(Double::doubleValue)
                .sum();
    }

    public double totalBebidas() {
        return totalPor(ItemPedido::getSubtotalBebida);
    }

    public double totalPlatos() {
        return totalPor(ItemPedido::getSubtotalPlato);
    }

    public double total() {
        return totalBebidas() + totalPlatos();
    }

    public boolean isConfirmado(){
        return confirmado;
    }
}