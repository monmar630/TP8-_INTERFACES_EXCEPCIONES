package parte1_ecommerce.interfaces;
public interface PagoConDescuento extends Pago {
    /**
     * Aplica un descuento (por ejemplo 0.10 para 10%) y devuelve el monto final
     */
    double aplicarDescuento(double monto, double porcentajeDescuento);
}

    

