package restaurante;

import org.junit.jupiter.api.Test;
import restaurante.modelo.Mesa;
import restaurante.modelo.Pedido;
import restaurante.modelo.Visa;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoOtros {

    @Test
    public void pagarSinConfirmarLanzaExcepcion() {

        Mesa mesa = new Mesa(3);
        FakeVentaRepository repo = new FakeVentaRepository();

        Exception ex = assertThrows(IllegalStateException.class,
                () -> mesa.pagarCuenta(new Visa(), 0.03, repo));

        assertEquals(Mesa.PEDIDO_NO_CONFIRMADO, ex.getMessage());
    }

    @Test
    public void platoInexistenteLanzaExcepcion() {

        Mesa mesa = new Mesa(3);

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> mesa.elegirPlato(999, 1));

        assertEquals(Mesa.PLATO_INEXISTENTE, ex.getMessage());
    }

    @Test
    public void bebidaInexistenteLanzaExcepcion() {

        Mesa mesa = new Mesa(3);

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> mesa.elegirBebida(999, 1, 1));

        assertEquals(Mesa.BEBIDA_INEXISTENTE, ex.getMessage());
    }

    @Test
    public void cantidadInvalidaLanzaExcepcion() {

        Mesa mesa = new Mesa(3);

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> mesa.elegirPlato(1, 0));

        assertEquals(Mesa.CANTIDAD_INVALIDA, ex.getMessage());
    }

    @Test
    public void propinaInvalidaLanzaExcepcion() {

        Mesa mesa = new Mesa(3);

        mesa.elegirPlato(1, 1);
        mesa.terminarPedido();

        FakeVentaRepository repo = new FakeVentaRepository();

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> mesa.pagarCuenta(new Visa(), 0.10, repo));

        assertEquals(Mesa.PROPINA_INVALIDA, ex.getMessage());
    }

    @Test
    public void tamanioInvalidoLanzaExcepcion() {

        Mesa mesa = new Mesa(3);

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> mesa.elegirBebida(0, 1, 99));

        assertEquals(Mesa.TAMANIO_INVALIDO, ex.getMessage());
    }

    @Test
    public void pedidoVacioLanzaExcepcion() {

        Mesa mesa = new Mesa(3);

        Exception ex = assertThrows(IllegalArgumentException.class,
                mesa::terminarPedido);

        assertEquals(Pedido.PEDIDO_VACIO, ex.getMessage());
    }

    @Test
    public void noSePuedeAgregarPlatoConPedidoConfirmado() {

        Mesa mesa = new Mesa(3);

        mesa.elegirPlato(1, 1);
        mesa.terminarPedido();

        Exception ex = assertThrows(IllegalStateException.class,
                () -> mesa.elegirPlato(2, 1));

        assertEquals(Pedido.PEDIDO_CONFIRMADO, ex.getMessage());
    }
}