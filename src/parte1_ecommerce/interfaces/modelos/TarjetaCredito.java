package parte1_ecommerce.modelos;
import parte1_ecommerce.interfaces.Pago;
public class TarjetaCredito implements Pago {
    private String numero;
    private String titular;

    public TarjetaCredito(String numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con Tarjeta de Crédito de " + titular + " por $" + String.format("%.2f", monto));
        return true;
    }
}



