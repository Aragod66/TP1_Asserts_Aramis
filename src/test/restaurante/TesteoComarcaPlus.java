package restaurante;

import org.junit.jupiter.api.Test;
import restaurante.modelo.Bebida;
import restaurante.modelo.ComarcaPlus;
import restaurante.modelo.Mesa;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoComarcaPlus {
    @Test
    public void pagarConComarcaPlus(){
        Mesa mesa = new Mesa(3);
        mesa.elegirPlato(1, 1);
        mesa.elegirPlato(2, 2);
        mesa.elegirBebida(0, 3, Bebida.CHICO);
        mesa.terminarPedido();

        System.out.println("Pago con ComarcaPlus: ");
        double resultado = mesa.pagarCuenta(new ComarcaPlus(), 0.02);
        double valorEsperado = 121.9512;
        assertEquals(valorEsperado, resultado, 0.01);
    }
}
