package app;

import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;
import model.Repartidor;

import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {


    public static void main(String[] args) {
        //no se me ocurrio alguna manera de adaptarlo al menu xd
        PedidoComida pedido1 = new PedidoComida(1, "Av. Principal 123", 5.0, "Pizza Hut", true);
        PedidoComida pedido2 = new PedidoComida(2, "Calle Norte 321", 6.0, "Burger King", true);
        PedidoEncomienda pedido3 = new PedidoEncomienda(3, "Av. Central 789", 8.0, 15.0);
        PedidoEncomienda pedido4 = new PedidoEncomienda(4, "Calle Este 987", 10.0, 25.0);
        PedidoExpress pedido5 = new PedidoExpress(5, "Av. Sur 654", 4.0);
        PedidoExpress pedido6 =new PedidoExpress(6, "Calle Secundaria 456", 3.0);


        /**
         * Instancias de repartidores
         */

        Repartidor repartidor1 = new Repartidor("Rodrigo Flores",
                Arrays.asList(pedido1, pedido2));
        Repartidor repartidor2 = new Repartidor("Luis Valdes",
                Arrays.asList(pedido3, pedido4));
        Repartidor repartidor3 = new Repartidor("Ana Sepulveda",
                Arrays.asList(pedido5, pedido6));

        /**
         * Manejo de hilos concurrentes
         */
        ExecutorService executor;
        try {
            executor = Executors.newFixedThreadPool(3);
            executor.execute(repartidor1);
            executor.execute(repartidor2);
            executor.execute(repartidor3);

            executor.shutdown();
        } catch (IllegalArgumentException e){
            System.out.println("Hubo un error durante la ejecucion de los hilos....");
        }


    }

}