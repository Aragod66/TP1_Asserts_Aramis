package restaurante.modelo;

import restaurante.db.VentaDAO;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.io.FileWriter;

public class Mesa {
    private int capacidad;
    private Pedido pedido;
    private Menu menu;
    //private List<Venta> ventas = new ArrayList<>();

    public static String PLATO_INEXISTENTE = "Plato inexistente";//
    public static String BEBIDA_INEXISTENTE = "Bebida inexistente";//
    public static String CANTIDAD_INVALIDA = "Cantidad invalida";//
    public static String PEDIDO_NO_CONFIRMADO = "El pedido no fue confirmado";//
    public static String PROPINA_INVALIDA = "Propina invalida";//
    public static String TAMANIO_INVALIDO = "tamanio invalido";//

    public Mesa(int capacidad) {
        this.capacidad = capacidad;
        this.menu = new Menu();
        this.pedido = new Pedido();
    }

    public void elegirPlato(int numPlato, int cantidad){

        if (numPlato < 0 || numPlato >= menu.getPlatos().size()) {
            throw new IllegalArgumentException(PLATO_INEXISTENTE);
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException(CANTIDAD_INVALIDA);
        }
        Producto producto = menu.getPlato(numPlato);
        pedido.agregarPlato(producto, cantidad);
    }

    public void elegirBebida(int numBebida, int cantidad, int tamanio){
        if (numBebida < 0 || numBebida >= menu.getBebidas().size()) {
            throw new IllegalArgumentException(BEBIDA_INEXISTENTE);
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(CANTIDAD_INVALIDA);
        }

        if(tamanio< Bebida.CHICO || tamanio>Bebida.GRANDE){
            throw new IllegalArgumentException(TAMANIO_INVALIDO);
        }

        Producto producto = menu.getBebida(numBebida);
        pedido.agregarBebida(producto, cantidad,tamanio);
    }

    public void mostrarMenuPlato(){
        System.out.println(menu.getPlatos());
    }

    public void mostrarMenuBebida(){
        System.out.println(menu.getBebidas());
    }

    public void terminarPedido(){
        pedido.confirmar();
    }

    public double pagarCuenta(Tarjeta tarjeta, double propina){
        if(!pedido.isConfirmado()){
            throw new IllegalStateException(PEDIDO_NO_CONFIRMADO);
        }

        if(propina != 0.02 && propina!= 0.03 && propina != 0.05){
            throw new IllegalArgumentException(PROPINA_INVALIDA);
        }

        double totalDescontado = tarjeta.aplicarDescuento(pedido);
        double propinaInt = totalDescontado * propina;
        double totalFinal = totalDescontado + propinaInt;

        Venta venta = new Venta(totalFinal, LocalDate.now());
        //ventas.add(venta);

        VentaDAO dao = new VentaDAO();
        dao.guardar(venta);

        escribirTxt(venta);

        return totalDescontado + propinaInt;


    }

    private void escribirTxt(Venta venta){
        try {
            FileWriter writer = new FileWriter("src/main/restaurante/datos/venta.txt", true);
            writer.write(venta.toFileFormat() + "\n");
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
