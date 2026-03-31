package restaurante.modelo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Menu {
    private ArrayList<Plato> menuPlatos  = new ArrayList<>();
    private ArrayList<Bebida> menuBebidas = new ArrayList<>();

    public Menu(){
        menuPlatos.add(new Plato("carne", 100));
        menuPlatos.add(new Plato("pollo", 80));
        menuPlatos.add(new Plato("empanada", 15));
        menuBebidas.add(new Bebida("agua", 4));
        menuBebidas.add(new Bebida("coca", 6));
        menuBebidas.add(new Bebida("jugo", 5));
    }

    public Collection<Plato> getPlatos(){
        return Collections.unmodifiableCollection(menuPlatos);
    }

    public Collection<Bebida> getBebidas(){
        return Collections.unmodifiableCollection(menuBebidas);
    }

    public Plato getPlato(int numPlato){
        return menuPlatos.get(numPlato);
    }

    public Bebida getBebida(int numBebida){
        return menuBebidas.get(numBebida);
    }

}

