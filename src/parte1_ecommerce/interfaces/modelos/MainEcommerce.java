package parte1_ecommerce; 

import parte1_ecommerce.modelos.*; 
import parte1_ecommerce.interfaces.*; 
public class MainEcommerce {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana Perez", "ana@example.com");
        Pedido pedido = new Pedido(cliente);

        Producto p1 = new Producto("Auriculares", 59.99);
        Producto p2 = new Producto("Mouse", 25.50);

        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);

        System.out.println(pedido);

        // Pagar con tarjeta
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678-9012-3456", "Ana Perez");
        pedido.pagarCon(tarjeta);

        // Crear otro pedido y pagar con PayPal aplicando descuento
        Pedido pedido2 = new Pedido(cliente);
        pedido2.agregarProducto(new Producto("Teclado", 45.0));
        PayPal payPal = new PayPal("ana@paypal.com");
        pedido2.pagarConDescuento(payPal, 0.10); // 10% descuento
    }
}


