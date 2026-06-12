package observadores;

import observador.Observador;

public class ClienteObserver implements Observador {
    @Override
    public void actualizar(String producto, double precioAnterior, double precioNuevo) {
        System.out.println("Cliente: " + nombreCliente + " -> El producto " + producto + " ahora cuesta S/" + precioNuevo);

    }

    private String nombreCliente;
    public ClienteObserver(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
}
