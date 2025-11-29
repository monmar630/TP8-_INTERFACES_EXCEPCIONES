package parte1_ecommerce.modelos;
import parte1_ecommerce.interfaces.PagoConDescuento;
public class PayPal implements PagoConDescuento {
    private String cuenta;

    public PayPal(String cuenta) {
        this.cuenta = cuenta;
    }

    @Override
public boolean procesarPago(double monto) {
    System.out.println("Procesando pago con PayPal (" + cuenta + ") por $" + String.format("%.2f", monto));
    return true;
}

@Override
public double aplicarDescuento(double monto, double porcentajeDescuento) {
    double finalMonto = monto * (1 - porcentajeDescuento);
    System.out.println("Aplicando descuento de " + String.format("%.1f", porcentajeDescuento * 100) + "%: $" + String.format("%.2f", finalMonto));
    return finalMonto;
}

}


