package ejercicio_2;

import java.util.ArrayList;
import java.util.List;

import ejercicio_2.clases.Mesero;
import ejercicio_2.clases.Pedido;
import ejercicio_2.clases.Plato;

public class main {
    
    public static void main(String[] args) {
        Restaurante restauranteDonCarlos = new Restaurante("Don Carlos");

        List<Plato> platosDisponibles = restauranteDonCarlos.platos;
        List<Mesero> meseros = restauranteDonCarlos.meseros;
        
        List<Plato> platosPedido = new ArrayList<Plato>();
        platosPedido.add(platosDisponibles.get(0));
        platosPedido.add(platosDisponibles.get(3));
        platosPedido.add(platosDisponibles.get(7));

        Pedido pedido = restauranteDonCarlos.generarPedido("1", platosPedido, meseros.get(0));
        
        System.out.println("Datos pedido: ");
        System.out.println("  Numero de mesa: " + pedido.numeroDeMesa);
        System.out.println("  Tiempo de entrega: " + pedido.tiempoDeEntrega);
        System.out.println("  Fecha: " + pedido.fecha);
        System.out.println("  Platos: ");
        for (Plato plato : pedido.platos) {
            System.out.println("  - " + plato.nombre);
        }
        System.out.println("--------------");
        System.out.println("Subtotal: " + pedido.totalPedido);
        System.out.println("Descuento: " + (pedido.totalPedido - pedido.valorACobrar));
        System.out.println("Valor a cobrar: " + pedido.valorACobrar);
        System.out.println("IVA: " + pedido.iva);
        System.out.println("Total: " + (pedido.valorACobrar + pedido.iva));


        pedido = restauranteDonCarlos.generarPedido("1", platosPedido, meseros.get(0));
        pedido = restauranteDonCarlos.generarPedido("2", platosPedido, meseros.get(0));
        pedido = restauranteDonCarlos.generarPedido("3", platosPedido, meseros.get(1));
        pedido = restauranteDonCarlos.generarPedido("4", platosPedido, meseros.get(1));

        System.out.println();
        System.out.println();
        System.out.println("Resumen pedidos meseros: ");
        restauranteDonCarlos.pedidosPorMesero();
    }
    
    
}
