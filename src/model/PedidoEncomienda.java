package model;

import Interfaces.Cancelable;
import Interfaces.Despachable;
import Interfaces.Rastreable;

import java.util.ArrayList;
import java.util.List;

public class PedidoEncomienda extends Pedido implements Cancelable, Despachable, Rastreable {
    private double capacidadpeso;
    private List<String> historial = new ArrayList<>();

    /**
     * Metodo constructor para subclase PedidoEncomienda
     * @param idpedido
     * @param direccion
     * @param distancia
     * @param capacidadpeso
     */
    public PedidoEncomienda(int idpedido, String direccion, double distancia, double capacidadpeso) {
        super(idpedido, direccion, distancia);
        this.capacidadpeso = capacidadpeso;
    }

    /**
     * Getter y Setters de subclase PedidoEncomienda
     * @return
     */
    public double getCapacidadpeso() {
        return capacidadpeso;
    }
    public void setCapacidadpeso(double capacidadpeso) {
        this.capacidadpeso = capacidadpeso;
    }

    public List<String> getHistorial() {
        return historial;
    }
    public void setHistorial(List<String> historial) {
        this.historial = historial;
    }

    /**
     * Metodos sobreescritos
     */


    @Override
    public void calcularTiempoEntrega() {
        double distancia = getDistancia();
        double tiempoentrega = 20 + (1.5 * distancia); //tiempo en minutos
        System.out.println("Tiempo de entrega estimado: " + (int) tiempoentrega + " min.");
    }

    @Override
    public String toString() {
        return "Tipo de Pedido: Encomienda";
    }

    @Override
    public void cancelar() {
        System.out.println("Su pedido de Encomienda ha sido cancelado...");
        System.out.println("Realizando devolucion del dinero");
        System.out.println("La aparicion de su dinero en su cuenta puede tardar en un plazo de 10 dias...");
        System.out.println("=====================================================================================");
        System.out.println("****** DETALLES DE LA OPERACION ******");
        String operacion = "Tipo de Pedido: ENCOMIENDA" + "\nID de pedido: " + getIdpedido()+"\nEstado del pedido: CANCELADO";
        System.out.println(operacion);
        historial.add(operacion);
    }

    @Override
    public void despachar() {
        System.out.println("El repartidor esta llegando a retirar el pedido");

        String operacion = "Tipo de pedido: ENCOMIENDA" + "\nID de pedido: " + getIdpedido() +"\nEstado del pedido: Despachado";
        System.out.println(operacion);
        System.out.println();
        historial.add(operacion);
    }

    @Override
    public List<String> verHistorial() {
        return new ArrayList<>(historial);
    }
}
