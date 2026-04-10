package restaurante.modelo;

public abstract class Producto {

    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    //no se como hacer esta parte de la logica sin que Bebida y Plato tengan la funcion del otro
    public double subtotalBebida(int cantidad, int tamanio){
        return 0;
    }

    public double subtotalPlato(int cantidad, int tamanio){
        return 0;
    }

}

