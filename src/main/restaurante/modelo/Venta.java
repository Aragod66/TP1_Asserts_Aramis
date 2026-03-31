package restaurante.modelo;

import java.time.LocalDate;

public class Venta {
    private double monto;
    private LocalDate fecha;

    public Venta(double monto, LocalDate fecha){
        this.monto = monto;
        this.fecha = fecha;
    }

    public String toFileFormat() {
        return fecha + "||" + monto;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}