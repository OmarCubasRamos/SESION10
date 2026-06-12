package caso2;

public class DescuentoRegular implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(double montoBase) {
        return montoBase * 0.05;
    }
}