package model;


import Interfaces.Cancelable;
import Interfaces.Despachable;
import Interfaces.Rastreable;

import java.util.ArrayList;
import java.util.List;

public class PedidoComida extends Pedido  implements Cancelable, Despachable, Rastreable {
    private String nombrerestaurante;
    private Boolean verificarmochila;
    private List<String> historial = new ArrayList<>();

    /**
     * Metodo constructor para subclase PedidoComida
     * @param idpedido
     * @param direccion
     * @param distancia
     * @param nombrerestaurante
     * @param verificarmochila
     */

    public PedidoComida(int idpedido, String direccion, double distancia, String nombrerestaurante, Boolean verificarmochila) {
        super(idpedido, direccion, distancia);
        this.nombrerestaurante = nombrerestaurante;
        this.verificarmochila = verificarmochila;

    }

    /**
     * Getters y Setter para la sublase PedidoComida
     * @return
     */

    public String getNombrerestaurante() {
        return nombrerestaurante;
    }
    public void setNombrerestaurante(String nombrerestaurante) {
        this.nombrerestaurante = nombrerestaurante;
    }

    public Boolean getVerificarmochila() {
        return verificarmochila;
    }
    public void setVerificarmochila(Boolean verificarmochila) {
        this.verificarmochila = verificarmochila;
    }

    /**
     * Metodos sobrescritos
     */


    @Override
    public void calcularTiempoEntrega() {
        double distancia = getDistancia();
        double tiempoentrega = 15 + (2 * distancia); //tiempo en minutos
        System.out.println("Tiempo de entrega estimado: " + (int) tiempoentrega + " min.");
    }

    @Override
    public String toString() {
        return "Tipo de pedido: Comida";
    }


    @Override
    public void cancelar() {
        System.out.println("Su pedido de Comida ha sido cancelado...");
        System.out.println("Realizando devolucion del dinero");
        System.out.println("La aparicion de su dinero en su cuenta puede tardar en un plazo de 10 dias...");
        System.out.println("=====================================================================================");
        System.out.println("****** DETALLES DE LA OPERACION ******");
        String operacion = "Tipo de Pedido: Comida" + "\nID de pedido: " + getIdpedido() + "\nRestaurant/Local: " + nombrerestaurante +"\nEstado del pedido: CANCELADO";
        System.out.println(operacion);
        historial.add(operacion);
    }

    @Override
    public void despachar() {
        System.out.println("El restaurante esta preparando su pedido para que prontamente sea despachado...");

        String operacion = "Tipo de pedido: Comida" + "\nID de pedido: " + getIdpedido() + "\nRestaurant/Local: " + nombrerestaurante;
        System.out.println(operacion);
        System.out.println();
        historial.add(operacion);
    }

    @Override
    public List<String> verHistorial() {
        return new ArrayList<>(historial);
    }
}
