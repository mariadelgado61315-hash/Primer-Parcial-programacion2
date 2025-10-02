package ejercicio_1.clases;

import ejercicio_1.enumeraciones.estadoLibro;

public class Libro {

    public String titulo;
    public String autor;
    public String isbn;
    public int numeroDePaginas;
    public estadoLibro estado; 

    public Libro(String titulo, String autor, String isbn, int numeroDePaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.numeroDePaginas = numeroDePaginas;
        this.estado = estadoLibro.disponible;
    }



}