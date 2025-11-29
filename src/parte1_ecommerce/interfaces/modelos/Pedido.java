package parte1_ecommerce.modelos;
import parte1_ecommerce.interfaces.*;
import java.util.ArrayList;
import java.util.List;

public class Pedido implements Pagable {
    public enum Estado { PENDIENTE, PAGADO, ENVIADO }

    private List<Producto> productos;
    private Cliente cliente;
    private Estado estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = Estado.PENDIENTE;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    public void cambiarEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
        // Notificar cliente del cambio de estado
        cliente.notificar("El pedido cambió a estado: " + nuevoEstado);
    }

    public boolean pagarCon(Pago medioPago) {
        double monto = calcularTotal();
        boolean exito = medioPago.procesarPago(monto);
        if (exito) {
            cambiarEstado(Estado.PAGADO);
        } else {
            cliente.notificar("Pago fallido.");
        }
        return exito;
    }

    public boolean pagarConDescuento(PagoConDescuento medioPago, double porcentajeDescuento) {
        double monto = calcularTotal();
        double montoConDesc = medioPago.aplicarDescuento(monto, porcentajeDescuento);
        boolean exito = medioPago.procesarPago(montoConDesc);
        if (exito) {
            cambiarEstado(Estado.PAGADO);
        } else {
            cliente.notificar("Pago con descuento fallido.");
        }
        return exito;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido para: ").append(cliente).append("\n");
        for (Producto p : productos) {
            sb.append("- ").append(p).append("\n");
        }
        sb.append("Total: $").append(String.format("%.2f", calcularTotal())).append("\n");
        sb.append("Estado: ").append(estado);
        return sb.toString();
    }
}


    
