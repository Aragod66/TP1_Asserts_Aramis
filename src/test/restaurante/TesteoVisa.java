package restaurante;
import org.junit.jupiter.api.Test;
import restaurante.modelo.Bebida;
import restaurante.modelo.Mesa;
import restaurante.modelo.Visa;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoVisa {
    @Test
    public void pagarConVisa(){
        Mesa mesa = new Mesa(3);
        mesa.elegirPlato(1, 1);
        mesa.elegirPlato(2, 2);
        mesa.elegirBebida(0, 3, Bebida.CHICO);
        mesa.terminarPedido();

        System.out.println("Pago con Visa: ");
        double resultado = mesa.pagarCuenta(new Visa(), 0.02);
        double valorEsperado = 124.0728;
        assertEquals(valorEsperado, resultado, 0.01);

    }
}
