package restaurante.service;

import restaurante.modelo.Venta;

import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class VentaFileRepository implements VentaRepository {

    private String path = "ventas.txt";

    @Override
    public void guardar(Venta venta) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String linea = venta.getFecha().format(formatter)
                + " || " + venta.getMonto();

        try (FileWriter writer = new FileWriter(path, true)) {
            writer.write(linea + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}