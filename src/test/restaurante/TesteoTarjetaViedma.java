package restaurante;
import org.junit.jupiter.api.Test;
import restaurante.modelo.Bebida;
import restaurante.modelo.Mesa;
import restaurante.modelo.TarjetaViedma;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoTarjetaViedma {

    @Test
    public void pagarConTarjetaViedma(){
        Mesa mesa = new Mesa(3);
        mesa.elegirPlato(1, 1);
        mesa.elegirPlato(2, 2);
        mesa.elegirBebida(0, 3, Bebida.CHICO);
        mesa.terminarPedido();

        System.out.println("Pago con TarjetaViedma: ");
        double resultado = mesa.pagarCuenta(new TarjetaViedma(), 0.02);
        double valorEsperado = 124.44;
        assertEquals(valorEsperado, resultado, 0.01);
    }
}
