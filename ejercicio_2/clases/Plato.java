package ejercicio_2.clases;

import ejercicio_2.enumeraciones.categoriaPlato;

public class Plato {

    public String nombre;
    public double precio;
    public categoriaPlato categoria;
    public int tiempoPreparacion;
    
    public Plato(String nombre, double precio, categoriaPlato categoria, int tiempoPreparacion) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.tiempoPreparacion = tiempoPreparacion;
    }
}
