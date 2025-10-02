package ejercicio_2.clases;

import java.time.LocalDate;
import java.util.List;

public class Pedido {
 
    public String numeroDeMesa;
    public List<Plato> platos;
    public Mesero mesero;
    public LocalDate fecha;
    public double totalPedido;
    public double valorACobrar;
    public double iva;
    public int tiempoDeEntrega;

    public Pedido(String numeroDeMesa, List<Plato> platos, Mesero mesero) {
        this.numeroDeMesa = numeroDeMesa;
        this.fecha = LocalDate.now();
        this.platos = platos;
        this.mesero = mesero;
        this.calcularPedido();
    }

    public void calcularPedido() {
        this.totalPedido = 0;
        this.tiempoDeEntrega = 0;
        for (Plato plato : this.platos) {
            this.totalPedido = totalPedido + plato.precio;
            this.tiempoDeEntrega = this.tiempoDeEntrega + plato.tiempoPreparacion;
        }

        if (this.totalPedido > 50000) {
            this.valorACobrar = this.totalPedido * 0.9;
        } else {
            this.valorACobrar = this.totalPedido;
        }

        this.iva = this.valorACobrar * 0.19;
    }

}
