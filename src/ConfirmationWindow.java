import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Segunda ventana: confirmación con detalle del pedido y dirección(es) de entrega.
 */
public class ConfirmationWindow extends JFrame {
    // Direcciones sucursal principal
    private static final String COFARMA_PRINCIPAL = "Calle 51 # 45-67 Medellin";
    private static final String EMPSEPHAR_PRINCIPAL = "Calle 10 # 23-45 Medellin";
    private static final String CEMEFAR_PRINCIPAL = "Carrera 5 # 12-34 Medellin";
    // Direcciones sucursal secundaria
    private static final String COFARMA_SECUNDARIA = "Carrera 43A # 1-50 Medellin";
    private static final String EMPSEPHAR_SECUNDARIA = "Calle 44 # 52-30 Medellin";
    private static final String CEMEFAR_SECUNDARIA = "Calle 33 # 43-82 Medellin";

    private final OrderForm orderForm;

    public ConfirmationWindow(OrderForm orderForm, String distributor, String medicineName,
                             String medicineType, int quantity, boolean principal, boolean secundaria) {
        this.orderForm = orderForm;
        setTitle("Farmacia - Confirmación de Pedido");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 320);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        int row = 0;
        mainPanel.add(new JLabel("Distribuidor:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(new JLabel(distributor), gbc);
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Medicamento:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(new JLabel(medicineName), gbc);
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(new JLabel(medicineType), gbc);
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Cantidad:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(new JLabel(String.valueOf(quantity)), gbc);
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Dirección de entrega:"), gbc);
        gbc.gridx = 1;
        String addressText = buildAddressText(distributor, principal, secundaria);
        JTextArea addressArea = new JTextArea(addressText, 3, 25);
        addressArea.setEditable(false);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        mainPanel.add(addressArea, gbc);

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton cancelButton = new JButton("Cancelar");
        JButton sendButton = new JButton("Enviar");
        cancelButton.addActionListener(e -> onCancel());
        sendButton.addActionListener(e -> onSend());
        buttonPanel.add(cancelButton);
        buttonPanel.add(sendButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                orderForm.showAgain();
            }
        });
    }

    private String getAddressForDistributor(String distributor, boolean isPrincipal) {
        if (isPrincipal) {
            switch (distributor) {
                case "Cofarma":
                    return COFARMA_PRINCIPAL;
                case "Empsephar":
                    return EMPSEPHAR_PRINCIPAL;
                case "Cemefar":
                    return CEMEFAR_PRINCIPAL;
                default:
                    return "";
            }
        } else {
            switch (distributor) {
                case "Cofarma":
                    return COFARMA_SECUNDARIA;
                case "Empsephar":
                    return EMPSEPHAR_SECUNDARIA;
                case "Cemefar":
                    return CEMEFAR_SECUNDARIA;
                default:
                    return "";
            }
        }
    }

    private String buildAddressText(String distributor, boolean principal, boolean secundaria) {
        if (principal && secundaria) {
            return "Principal: " + getAddressForDistributor(distributor, true)
                    + "\nSecundaria: " + getAddressForDistributor(distributor, false);
        }
        if (principal) {
            return "Principal: " + getAddressForDistributor(distributor, true);
        }
        return "Secundaria: " + getAddressForDistributor(distributor, false);
    }

    private void onCancel() {
        dispose();
        orderForm.showAgain();
    }

    private void onSend() {
        System.out.println("Pedido enviado");
        dispose();
        orderForm.showAgain();
    }
}
