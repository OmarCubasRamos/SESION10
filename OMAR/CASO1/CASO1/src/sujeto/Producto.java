package sujeto;
import observador.Observador;
import java.util.ArrayList;

public class Producto {
    private String nombre;
    private double precio;

    private ArrayList<Observador> observadores;

    public Producto(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
        observadores = new ArrayList<>();
    }
    public void registrarObservador(Observador observador){
        observadores.add(observador);

    }
    public void eliminarObservador(Observador observador){
        observadores.remove(observador);

    }
    public void setPrecio(double precioNuevo){
        double precioAnterior = precio;
        precio = precioNuevo;
        notificarObservadores(precioAnterior, precioNuevo);
    }

    private void notificarObservadores(double precioAnterior, double precioNuevo) {
        for (int i = 0; i < observadores.size(); i++){
            observadores.get(i).actualizar(nombre, precioAnterior, precioNuevo);
        }
    }

}
