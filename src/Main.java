import javax.swing.*;

/**
 * Punto de entrada principal del sistema de pedidos de farmacia.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            OrderForm orderForm = new OrderForm();
            orderForm.setVisible(true);
        });
    }
}
