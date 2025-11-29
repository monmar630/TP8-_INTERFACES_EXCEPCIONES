package parte1_ecommerce.modelos;
import parte1_ecommerce.interfaces.Notificable;
public class Cliente implements Notificable {
    private String nombre;
    private String email;

    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    @Override
    public void notificar(String mensaje) {
        // Simulación simple de notificación
        System.out.println("Notificación a " + nombre + " (" + email + "): " + mensaje);
    }

    @Override
    public String toString() {
        return nombre + " <" + email + ">";
    }
}


