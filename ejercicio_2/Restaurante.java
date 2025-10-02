package ejercicio_2;

import java.util.ArrayList;
import java.util.List;

import ejercicio_2.clases.Mesero;
import ejercicio_2.clases.Pedido;
import ejercicio_2.clases.Plato;
import ejercicio_2.enumeraciones.categoriaPlato;

public class Restaurante {

    String nombre;
    List<Plato> platos;
    List<Pedido> pedidos;
    List<Mesero> meseros;

    public Restaurante(String nombre) {
        this.nombre = nombre;
        this.platos = this.obtenerPlatos();
        this.meseros = this.obtenerMeseros();
        this.pedidos = new ArrayList<Pedido>();
    }

    public List<Plato> obtenerPlatos() {
        Plato plato01 = new Plato("Ensala pequeña", 10000, categoriaPlato.entrada, 10);
        Plato plato02 = new Plato("Tomates gratinados", 20000, categoriaPlato.entrada, 10);
        Plato plato03 = new Plato("Empanada italiana", 15000, categoriaPlato.entrada, 5);
        Plato plato04 = new Plato("Ravioles", 35000, categoriaPlato.platoFuerte, 30);
        Plato plato05 = new Plato("Ensalada cesar", 30000, categoriaPlato.platoFuerte, 20);
        Plato plato06 = new Plato("Lasaña", 25000, categoriaPlato.platoFuerte, 30);
        Plato plato07 = new Plato("Canelones", 30000, categoriaPlato.platoFuerte, 40);
        Plato plato08 = new Plato("Tiramisu", 10000, categoriaPlato.postre, 5);
        Plato plato09 = new Plato("Brownie con helado", 15000, categoriaPlato.postre, 5);
        Plato plato10 = new Plato("Helado frito", 20000, categoriaPlato.postre, 10);

        List<Plato> platos = new ArrayList<Plato>();
        platos.add(plato01);
        platos.add(plato02);
        platos.add(plato03);
        platos.add(plato04);
        platos.add(plato05);
        platos.add(plato06);
        platos.add(plato07);
        platos.add(plato08);
        platos.add(plato09);
        platos.add(plato10);

        return platos;
    }

    public List<Mesero> obtenerMeseros() {
        Mesero mesero1 = new Mesero("Jose", "CD001");
        Mesero mesero2 = new Mesero("Andrea", "CD002");
        Mesero mesero3 = new Mesero("Pepe", "CD003");
        Mesero mesero4 = new Mesero("Lina", "CD004");
        Mesero mesero5 = new Mesero("Luis", "CD005");

        List<Mesero> meseros = new ArrayList<Mesero>();

        meseros.add(mesero1);
        meseros.add(mesero2);
        meseros.add(mesero3);
        meseros.add(mesero4);
        meseros.add(mesero5);

        return meseros;
    }

    public Pedido generarPedido(String numeroDeMesa, List<Plato> platos, Mesero mesero) {
        Pedido pedido = new Pedido(numeroDeMesa, platos, mesero);
        this.pedidos.add(pedido);

        return pedido;
    }

    public void pedidosPorMesero() {
        for (Mesero mesero : meseros) {
            int contadorPedidosPorMesero = 0;
            for (Pedido pedido : pedidos) {
                if (pedido.mesero.codigo.equals(mesero.codigo)) {
                    contadorPedidosPorMesero++;
                }
            }
            System.out.println("  Mesero: " + mesero.nombre + " codigo: " + mesero.codigo + " Pedidos hoy: " + contadorPedidosPorMesero);
        }
    }

}
