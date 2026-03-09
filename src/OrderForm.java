import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.Pattern;

/**
 * Primera ventana: formulario de pedido con nombre del medicamento, tipo, cantidad, distribuidor y sucursal.
 */
public class OrderForm extends JFrame {
    private static final String PLACEHOLDER_TYPE = "Seleccione tipo...";
    private static final String[] MEDICINE_TYPES = {
        PLACEHOLDER_TYPE, "Analgesico", "Analeptico", "Anestesico", "Antiacido", "Antidepresivo", "Antibiotico"
    };
    private static final String[] DISTRIBUTORS = { "Cofarma", "Empsephar", "Cemefar" };
    private static final Pattern ALPHANUMERIC = Pattern.compile("^[a-zA-Z0-9\\s]+$");

    private JTextField medicineNameField;
    private JComboBox<String> medicineTypeCombo;
    private JTextField quantityField;
    private ButtonGroup distributorGroup;
    private JRadioButton cofarmaRadio, empsepharRadio, cemefarRadio;
    private JCheckBox principalCheck, secundariaCheck;
    private JButton confirmButton, clearButton;

    public OrderForm() {
        setTitle("Farmacia - Formulario de Pedido");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Nombre del medicamento
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Nombre del medicamento:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        medicineNameField = new JTextField(20);
        mainPanel.add(medicineNameField, gbc);
        row++;
        gbc.weightx = 0;

        // Tipo de medicamento
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Tipo de medicamento:"), gbc);
        gbc.gridx = 1;
        medicineTypeCombo = new JComboBox<>(MEDICINE_TYPES);
        medicineTypeCombo.setSelectedIndex(0);
        mainPanel.add(medicineTypeCombo, gbc);
        row++;

        // Cantidad
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Cantidad:"), gbc);
        gbc.gridx = 1;
        quantityField = new JTextField(10);
        mainPanel.add(quantityField, gbc);
        row++;

        // Distribuidor
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Distribuidor:"), gbc);
        gbc.gridx = 1;
        JPanel distributorPanel = new JPanel(new GridLayout(3, 1, 0, 2));
        distributorGroup = new ButtonGroup();
        cofarmaRadio = new JRadioButton("Cofarma");
        empsepharRadio = new JRadioButton("Empsephar");
        cemefarRadio = new JRadioButton("Cemefar");
        distributorGroup.add(cofarmaRadio);
        distributorGroup.add(empsepharRadio);
        distributorGroup.add(cemefarRadio);
        distributorPanel.add(cofarmaRadio);
        distributorPanel.add(empsepharRadio);
        distributorPanel.add(cemefarRadio);
        mainPanel.add(distributorPanel, gbc);
        row++;

        // Sucursal
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Sucursal:"), gbc);
        gbc.gridx = 1;
        JPanel branchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        principalCheck = new JCheckBox("Principal");
        secundariaCheck = new JCheckBox("Secundaria");
        branchPanel.add(principalCheck);
        branchPanel.add(secundariaCheck);
        mainPanel.add(branchPanel, gbc);
        row++;

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        confirmButton = new JButton("Confirmar");
        clearButton = new JButton("Limpiar");
        confirmButton.addActionListener(e -> onConfirm());
        clearButton.addActionListener(e -> onClear());
        buttonPanel.add(confirmButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void onConfirm() {
        String name = medicineNameField.getText() != null ? medicineNameField.getText().trim() : "";
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre del medicamento es obligatorio.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!ALPHANUMERIC.matcher(name).matches()) {
            JOptionPane.showMessageDialog(this, "El nombre del medicamento debe ser alfanumérico.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Object typeSel = medicineTypeCombo.getSelectedItem();
        if (typeSel == null || PLACEHOLDER_TYPE.equals(typeSel.toString())) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un tipo de medicamento.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String medicineType = typeSel.toString();

        String qtyStr = quantityField.getText() != null ? quantityField.getText().trim() : "";
        if (qtyStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La cantidad es obligatoria.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int quantity;
        try {
            quantity = Integer.parseInt(qtyStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (quantity <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un entero positivo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String distributor = null;
        if (cofarmaRadio.isSelected()) distributor = "Cofarma";
        else if (empsepharRadio.isSelected()) distributor = "Empsephar";
        else if (cemefarRadio.isSelected()) distributor = "Cemefar";
        if (distributor == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un distribuidor.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean principal = principalCheck.isSelected();
        boolean secundaria = secundariaCheck.isSelected();
        if (!principal && !secundaria) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar al menos una sucursal.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        setVisible(false);
        ConfirmationWindow confirmation = new ConfirmationWindow(this, distributor, name, medicineType, quantity, principal, secundaria);
        confirmation.setVisible(true);
    }

    private void onClear() {
        medicineNameField.setText("");
        medicineTypeCombo.setSelectedIndex(0);
        quantityField.setText("");
        distributorGroup.clearSelection();
        principalCheck.setSelected(false);
        secundariaCheck.setSelected(false);
    }

    public void showAgain() {
        setVisible(true);
    }
}
