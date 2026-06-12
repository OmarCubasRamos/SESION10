package caso2;

public class Venta {

    private double monto;
    private EstrategiaDescuento estrategia;

    public Venta(double monto, EstrategiaDescuento estrategia) {
        this.monto = monto;
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaDescuento estrategia) {
        this.estrategia = estrategia;
    }

    public void calcularTotal() {

        double descuento =
                estrategia.calcularDescuento(monto);

        double total =
                monto - descuento;

        System.out.printf(
                "Subtotal: S/%.2f | Descuento: S/%.2f | Total: S/%.2f%n",
                monto,
                descuento,
                total
        );
    }
}