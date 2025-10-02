package ejercicio_1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import ejercicio_1.clases.Libro;
import ejercicio_1.clases.Prestamo;
import ejercicio_1.clases.Usuario;
import ejercicio_1.enumeraciones.estadoLibro;

public class Biblioteca {
   
    List<Libro> libros;
    List<Usuario> usuarios;
    List<Prestamo> prestamos;
    
    public Biblioteca() {
        this.libros = this.obtenerLibros();
        this.usuarios = this.obtenerUsuarios();
        this.prestamos = new ArrayList<Prestamo>();
    }

    private List<Libro> obtenerLibros() {
        Libro libro1 = new Libro("El Quijote de la Mancha", "Miguel De Cervantes Saavedra", "IS001", 1300);
        Libro libro2 = new Libro("El Principito", "Antoine De Saint", "IS002", 250);
        Libro libro3 = new Libro("El Padrino", "Mario Puzo", "IS003", 500);
        Libro libro4 = new Libro("El Coronel no tiene quen le escriba ", "Gabiel Garcia Marquez", "IS004", 300);
        Libro libro5 = new Libro("De las alas de caracoli", "Jairo Hanibal Niño", "IS005", 100);
    
        List<Libro> libros = new ArrayList<Libro>();

        libros.add(libro1);
        libros.add(libro2);
        libros.add(libro3);
        libros.add(libro4);
        libros.add(libro5);

        return libros;
    }

    private List<Usuario> obtenerUsuarios() {
        Usuario usuario1 = new Usuario("Pepito Perez", "1000");
        Usuario usuario2 = new Usuario("Jhon Doe", "1001");
        Usuario usuario3 = new Usuario("Jane Doe", "1002");
        Usuario usuario4 = new Usuario("Leonardo Davinci", "1003");
        Usuario usuario5 = new Usuario("Miguel Angel", "1004");

        List<Usuario> usuarios = new ArrayList<Usuario>();

        usuarios.add(usuario1);
        usuarios.add(usuario2);
        usuarios.add(usuario3);
        usuarios.add(usuario4);
        usuarios.add(usuario5);

        return usuarios;
    }

    public Libro buscarLibro(String isbnLibro) {
        Libro libroEcnontrado = null;
        for (Libro libro : libros) {
            if (libro.isbn.equals(isbnLibro)) {
                libroEcnontrado = libro;
                break;
            }
        }
        
        return libroEcnontrado;
    }

    public Usuario buscarUsuario(String cedulaUsuario) {
        Usuario usuarioEncontrado = null;
        for (Usuario usuario : usuarios) {
            if (usuario.cedula.equals(cedulaUsuario)) {
                usuarioEncontrado = usuario;
                break;
            }
        }
        
        return usuarioEncontrado;
    }

    public String generarPrestamo(String isbnLibro, String cedulaUsuario) {
        Libro libroEcnontrado = buscarLibro(isbnLibro);

        if (libroEcnontrado == null) {
            return "Libro no encontrado";
        }

        if (libroEcnontrado.estado == estadoLibro.prestado) {
            return "Libro no disponible";
        }

        Usuario usuarioEncontrado = buscarUsuario(cedulaUsuario);

        if (usuarioEncontrado == null) {
            return "Usuario no registrado";
        }

        int cantidadPrestamos = 0;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.usuario.cedula.equals(usuarioEncontrado.cedula)) {
                cantidadPrestamos++;
            }
        }

        if (cantidadPrestamos >= 3) {
            return "Maximo de prestamos alcanzado";
        }

        Prestamo prestamo = new Prestamo(usuarioEncontrado, libroEcnontrado);
        prestamos.add(prestamo);
        libroEcnontrado.estado = estadoLibro.prestado;
        return "Prestamo exitoso libro: " + isbnLibro + " usuario: " + cedulaUsuario;
    }

    public String devolucionLibro(String isbnLibro, String cedulaUsuario, LocalDate fechaDevolucion) {
        Libro libroEcnontrado = buscarLibro(isbnLibro);

        if (libroEcnontrado == null) {
            return "Libro no encontrado";
        }

        Usuario usuarioEncontrado = buscarUsuario(cedulaUsuario);

        if (usuarioEncontrado == null) {
            return "Usuario no registrado";
        }

        Prestamo prestamoEncontrado = null;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.usuario.cedula.equals(usuarioEncontrado.cedula) && prestamo.libro.isbn.equals(libroEcnontrado.isbn)) {
                prestamoEncontrado = prestamo;
                break;
            }
        }

        if (prestamoEncontrado == null) {
            return "Prestamo no encontrado";
        }

        long dias = ChronoUnit.DAYS.between(prestamoEncontrado.fecha, fechaDevolucion);

        if (dias < 15) {
            return "Devolucion exitosa";
        } else {
            return "Genera multa de: " + (dias * 2000);
        }
    }    
}