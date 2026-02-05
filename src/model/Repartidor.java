package model;

import java.util.ArrayList;
import java.util.List;

import java.util.Random;

public class Repartidor implements Runnable{
    private String nombrerepartidor;
    private List<Pedido> listapedidos = new ArrayList<>();
    private Random random = new Random();

    public Repartidor(String nombreRepartidor, List<Pedido> listapedidos) {
        this.nombrerepartidor = nombreRepartidor;
        this.listapedidos = listapedidos;
    }

    public String getNombrerepartidor() {
        return nombrerepartidor;
    }
    public void setNombrerepartidor(String nombrerepartidor) {
        this.nombrerepartidor = nombrerepartidor;
    }

    public List<Pedido> getListapedidos() {
        return listapedidos;
    }
    public void setListapedidos(List<Pedido> listapedidos) {
        this.listapedidos = listapedidos;
    }

    @Override
    public void run() {
        System.out.println("Repartidor/a " + nombrerepartidor.toUpperCase() + " ha sido asignado/a a su pedido");
        System.out.println("======================================================");

        for(Pedido pedido: listapedidos){
            System.out.println("Repartidor/a " + nombrerepartidor.toUpperCase() + " Se encuentra en direccion al destino: " + pedido.getDireccion());
            System.out.println("======================================================");
            try{
                int tiempoEntrega = 1000 + random.nextInt(10000); // 1-10 segundos
                Thread.sleep(tiempoEntrega);
            } catch (InterruptedException e){
                System.out.println("Su pedido " + pedido.getIdpedido() + " Que ha sido asignado al repartidor "+ nombrerepartidor.toUpperCase() + "ha sido interrumpido...");
                Thread.currentThread().interrupt(); // Restablece el estado de interrupción
            }
            System.out.println("======================================================");
            System.out.println("La/El repartidor/a " + nombrerepartidor.toUpperCase() + " ha entregado sus pedidos...");
        }
    }
}
