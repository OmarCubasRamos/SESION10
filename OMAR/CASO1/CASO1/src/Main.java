import sujeto.Producto;
import observadores.ClienteObserver;
import observadores.HistorialObserver;
import observadores.MarketingObserver;


public class Main {
    public static void main(String[] args) {

        Producto laptop = new Producto("Laptop Gamer", 5000);

        ClienteObserver cliente1 = new ClienteObserver("Bruce");

        ClienteObserver cliente2 = new ClienteObserver("Irma");

        HistorialObserver historial = new HistorialObserver();

        MarketingObserver marketing = new MarketingObserver();

        laptop.registrarObservador(cliente1);
        laptop.registrarObservador(cliente2);
        laptop.registrarObservador(historial);
        laptop.registrarObservador(marketing);

        System.out.println("--- CAMBIO 1 ---");
        laptop.setPrecio(5200);

        System.out.println();

        System.out.println("--- CAMBIO 2 ---");
        laptop.setPrecio(4500);

        System.out.println();

        System.out.println("--- CAMBIO 3 ---");
        laptop.setPrecio(3000);
    }
}
