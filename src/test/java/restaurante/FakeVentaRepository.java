package restaurante;

import restaurante.modelo.Venta;
import restaurante.service.VentaRepository;

import java.util.ArrayList;
import java.util.List;

public class FakeVentaRepository implements VentaRepository {

    public List<Venta> ventas = new ArrayList<>();

    @Override
    public void guardar(Venta venta) {
        ventas.add(venta);
    }
}