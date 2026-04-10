package restaurante;

import org.junit.jupiter.api.Test;
import restaurante.modelo.Bebida;
import restaurante.modelo.Mastercard;
import restaurante.modelo.Mesa;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoMastercard {

    @Test
    public void pagarConMastercard(){

        Mesa mesa = new Mesa(3);

        mesa.elegirPlato(1, 1);
        mesa.elegirPlato(2, 2);
        mesa.elegirBebida(0, 3, Bebida.CHICO);
        mesa.terminarPedido();

        FakeVentaRepository repo = new FakeVentaRepository();

        double resultado = mesa.pagarCuenta(new Mastercard(), 0.02, repo);

        double valorEsperado = 122.196;

        assertEquals(valorEsperado, resultado, 0.01);
        assertEquals(1, repo.ventas.size());
    }
}