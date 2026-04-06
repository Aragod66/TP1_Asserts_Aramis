package restaurante.modelo;

import java.time.LocalDate;

public class Venta {
    private double monto;
    private LocalDate fecha;
    private int idVenta;

    public Venta(int idVenta, double monto, LocalDate fecha){
        this.idVenta = idVenta;
        this.monto = monto;
        this.fecha = fecha;
    }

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

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
}