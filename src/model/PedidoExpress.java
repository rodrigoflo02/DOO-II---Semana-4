package model;

import Interfaces.Cancelable;
import Interfaces.Despachable;
import Interfaces.Rastreable;

import java.util.ArrayList;
import java.util.List;

public class PedidoExpress extends Pedido implements Cancelable, Despachable, Rastreable {
    private List<String> historial = new ArrayList<>();

    /**
     * Constructor de la subclase PedidoExpress
     * @param idpedido
     * @param direccion
     * @param distancia
     */

    public PedidoExpress(int idpedido, String direccion, double distancia) {
        super(idpedido, direccion, distancia);
    }

    /**
     * Getters y Setters de subclase PedidoExpress
     * @return
     */
    public List<String> getHistorial() {
        return historial;
    }
    public void setHistorial(List<String> historial) {
        this.historial = historial;
    }

    /**
     * Metodos Sobreescritos
     */

    @Override
    public void calcularTiempoEntrega() {
        double distancia = getDistancia();
        int tiempoentrega = 10;
        if (distancia > 5){
            tiempoentrega = 15;
        }
        System.out.println("Tiempo de entrega estimado: " +  tiempoentrega + " min.");
    }


    @Override
    public String toString() {
        return "Tipo de pedido: Express";
    }

    @Override
    public void cancelar() {
        System.out.println("Su pedido Express ha sido cancelado...");
        System.out.println("Realizando devolucion del dinero");
        System.out.println("La aparicion de su dinero en su cuenta puede tardar en un plazo de 10 dias...");
        System.out.println("=====================================================================================");
        System.out.println("****** DETALLES DE LA OPERACION ******");
        String operacion = "Tipo de Pedido: EXPRESS" + "\nID de pedido: " + getIdpedido() +"\nEstado del pedido: CANCELADO";
        System.out.println(operacion);
        historial.add(operacion);
    }

    @Override
    public void despachar() {
        System.out.println("El repartidor esta llegando al supermercado/farmacia para retirar el pedido");

        String operacion = "Tipo de pedido: Express" + "\nID de pedido: " + getIdpedido() +"\nEstado del pedido: Despachado";
        System.out.println(operacion);
        System.out.println();

        historial.add(operacion);
    }

    @Override
    public List<String> verHistorial() {
        return new ArrayList<>(historial);
    }
}
