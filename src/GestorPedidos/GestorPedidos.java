package GestorPedidos;

import Interfaces.Cancelable;
import Interfaces.Despachable;
import Interfaces.Rastreable;
import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;

import java.util.ArrayList;
import java.util.List;

public class GestorPedidos {
    private List<Cancelable> listacancelables = new ArrayList<>();
    private List<Despachable> listadespachables = new ArrayList<>();
    private List<Rastreable> listarastreables = new ArrayList<>();

    /**
     * Metodos
     */

    public void crearPedidosComida(PedidoComida pedido_comida){
        //PedidoComida pedido_comida = new PedidoComida(1, "Avenida Siempre Viva 123", 10, "Rodrigo Flores", "Aji Seco", true);
        System.out.println("========================= RESUMEN DEL PEDIDO =========================");
        System.out.println(pedido_comida);
        pedido_comida.mostrarResumen();
        pedido_comida.calcularTiempoEntrega();
        System.out.println("---------------");
        System.out.println();


        listacancelables.add(pedido_comida);
        listadespachables.add(pedido_comida);
        listarastreables.add(pedido_comida);
    }

    public void crearPedidosEncomienda(PedidoEncomienda pedido_encomienda) {
        //PedidoEncomienda pedido_encomienda = new PedidoEncomienda(2,"Avenida Concha y Toro 4512", 5, "Juan Alvarez", 20);
        System.out.println("========================= RESUMEN DEL PEDIDO =========================");
        System.out.println(pedido_encomienda);
        pedido_encomienda.mostrarResumen();
        pedido_encomienda.calcularTiempoEntrega();
        System.out.println("---------------");
        System.out.println();

        listacancelables.add(pedido_encomienda);
        listadespachables.add(pedido_encomienda);
        listarastreables.add(pedido_encomienda);
    }

    public void crearPedidosExpress(PedidoExpress pedido_express){
        //PedidoExpress pedido_express = new PedidoExpress(3,"Avenida Concha y Toro 4512", 5, "Esleithon  Fernandez");
        System.out.println("========================= RESUMEN DEL PEDIDO =========================");
        System.out.println(pedido_express);
        pedido_express.mostrarResumen();
        pedido_express.calcularTiempoEntrega();
        System.out.println("---------------");
        System.out.println();

        listacancelables.add(pedido_express);
        listadespachables.add(pedido_express);
        listarastreables.add(pedido_express);
    }

    /**
     * Metodos para cancelar Pedidos
     */

    public void llamarCancelableComida(){
        for(Cancelable c : listacancelables){
            if (c instanceof PedidoComida){
                c.cancelar();
            }
        }
    }
    public void llamarCancelableEncomienda(){
        for(Cancelable c : listacancelables){
            if (c instanceof PedidoEncomienda){
                c.cancelar();}
        }
    }
    public void llamarCancelableExpress(){
        for(Cancelable c : listacancelables){
            if (c instanceof PedidoExpress){
                c.cancelar();
            }
        }
    }

    /**
     * Metodos para despachar pedidos
     */

    public void llamarDespachableComida(){
        for(Despachable d : listadespachables){
            if (d instanceof PedidoComida) {
                d.despachar();
            }
        }
    }
    public void llamarDespachableEncomienda(){
        for(Despachable d : listadespachables){
            if (d instanceof PedidoEncomienda) {
                d.despachar();
            }
        }
    }
    public void llamarDespachableExpress(){
        for(Despachable d : listadespachables){
            if (d instanceof PedidoExpress) {
                d.despachar();
            }
        }
    }

    /**
     * Metodos para gestionar el historial
     */

    public void llamarHistorialComida(){
        for (Rastreable r : listarastreables) {
            if (r instanceof PedidoComida) {
                System.out.println("******** PEDIDOS COMIDA ******** ");
                List<String> historial = r.verHistorial();
                for (String registro : historial) {
                    System.out.println(registro);
                    System.out.println("-------------------------------");
                }
            }
        }
    }
    public void llamarHistorialEncomienda(){
        for (Rastreable r : listarastreables) {
            if (r instanceof PedidoEncomienda) {
                System.out.println("******** PEDIDOS ENCOMIENDA ******** ");
                List<String> historial = r.verHistorial();
                for (String registro : historial) {
                    System.out.println(registro);
                    System.out.println("-------------------------------");
                }
            }
        }
    }
    public void llamarHistorialExpress(){
        for (Rastreable r : listarastreables) {
            if (r instanceof PedidoExpress) {
                System.out.println("******** PEDIDOS EXPRESS ******** ");
                List<String> historial = r.verHistorial();
                for (String registro : historial) {
                    System.out.println(registro);
                    System.out.println("-------------------------------");
                }
            }
        }
    }
    public void llamarHistorialCompleto(){
        for (Rastreable r : listarastreables) {
            if (r instanceof PedidoComida) {
                System.out.println("******** PEDIDOS COMIDA ******** ");
                List<String> historial = r.verHistorial();
                for (String registro : historial) {
                    System.out.println(registro);
                    System.out.println("-------------------------------");
                }
            } else if (r instanceof PedidoEncomienda) {
                System.out.println("******** PEDIDOS ENCOMIENDA ******** ");
                List<String> historial = r.verHistorial();
                for (String registro : historial) {
                    System.out.println(registro);
                    System.out.println("-------------------------------");
                }
            } else if (r instanceof PedidoExpress) {
                System.out.println("******** PEDIDOS EXPRESS ******** ");
                List<String> historial = r.verHistorial();
                for (String registro : historial) {
                    System.out.println(registro);
                    System.out.println("-------------------------------");
                }
            }
            System.out.println(); // Línea en blanco entre tipos de pedido
        }
    }
}
