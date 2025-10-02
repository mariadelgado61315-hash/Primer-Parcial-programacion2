package ejercicio_1.clases;

import java.time.LocalDate;

public class Prestamo {
    
    public Usuario usuario;
    public Libro libro;
    public LocalDate fecha; 

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fecha = LocalDate.now();
    }

}
