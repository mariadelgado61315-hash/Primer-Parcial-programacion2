package ejercicio_1;
import java.time.LocalDate;

public class main {
    
    public static void main(String[] args) {
        String respuesta = "";
        
        System.out.println("Iniciando biblioteca");
        Biblioteca biblioteca = new Biblioteca();
        System.out.println("Biblioteca inicada");

        System.out.println("Caso 1: Libro no existe");
        respuesta = biblioteca.generarPrestamo("no existe", "1000");
        System.out.println("Respuesta: " + respuesta);

        System.out.println("Caso 2: Usuario no existe");
        respuesta = biblioteca.generarPrestamo("IS001", "no existe");
        System.out.println("Respuesta: " + respuesta);
        
        System.out.println("Caso 3: Prestamos exitosos");
        respuesta = biblioteca.generarPrestamo("IS001", "1000");
        System.out.println("Respuesta: " + respuesta);
        respuesta = biblioteca.generarPrestamo("IS002", "1000");
        System.out.println("Respuesta: " + respuesta);
        respuesta = biblioteca.generarPrestamo("IS003", "1000");
        System.out.println("Respuesta: " + respuesta);

        System.out.println("Caso 4: Libro ya prestado");
        respuesta = biblioteca.generarPrestamo("IS003", "1001");
        System.out.println("Respuesta: " + respuesta);

        System.out.println("Caso 5: Execede numero de prestamos");
        respuesta = biblioteca.generarPrestamo("IS004", "1000");
        System.out.println("Respuesta: " + respuesta);
        
        System.out.println("Caso 6: Devolucion correcta");
        respuesta = biblioteca.devolucionLibro("IS002", "1000", LocalDate.of(2025, 10, 14));
        System.out.println("Respuesta: " + respuesta);

        System.out.println("Caso 7: Devolucion con multa");
        respuesta = biblioteca.devolucionLibro("IS003", "1000", LocalDate.of(2025, 11, 5));
        System.out.println("Respuesta: " + respuesta);
    }
}
