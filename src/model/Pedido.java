package model;

public abstract class Pedido {
    private int idpedido;
    private String direccion;
    private double distancia;


    public Pedido(int idpedido, String direccion, double distancia) {
        this.idpedido = idpedido;
        this.direccion = direccion;
        this.distancia = distancia;

    }

    public int getIdpedido() {
        return idpedido;
    }
    public void setIdpedido(int idpedido) {
        this.idpedido = idpedido;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getDistancia() {
        return distancia;
    }
    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public void mostrarResumen(){
        System.out.println("ID de pedido: " + idpedido);
        System.out.println("Direccion de entrega: " + direccion);
        System.out.println("Distancia: " + distancia);
    };

    public abstract void calcularTiempoEntrega();

}
