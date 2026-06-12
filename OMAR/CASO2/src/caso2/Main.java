package caso2;

/*
Patrón Strategy

Permite cambiar el algoritmo de descuento
sin modificar la clase Venta.
Cada descuento se implementa como una estrategia.
*/

public class Main {

    public static void main(String[] args) {

        Venta venta1 =
                new Venta(
                        500,
                        new DescuentoRegular()
                );

        Venta venta2 =
                new Venta(
                        500,
                        new DescuentoVIP()
                );

        Venta venta3 =
                new Venta(
                        500,
                        new DescuentoPromocion()
                );

        Venta venta4 =
                new Venta(
                        1000,
                        new DescuentoRegular()
                );

        System.out.println("===== VENTA 1 =====");
        venta1.calcularTotal();

        System.out.println("\n===== VENTA 2 =====");
        venta2.calcularTotal();

        System.out.println("\n===== VENTA 3 =====");
        venta3.calcularTotal();

        System.out.println("\n===== VENTA 4 =====");
        venta4.calcularTotal();

        System.out.println("\n===== CAMBIO DE ESTRATEGIA =====");

        venta4.setEstrategia(
                new DescuentoVIP()
        );

        venta4.calcularTotal();
    }
}