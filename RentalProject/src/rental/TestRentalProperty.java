package rental;

import rental.service.RentalPropertyService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TestRentalProperty extends JFrame {
    private final JTextField idField = new JTextField();
    private final JTextField cityField = new JTextField();
    private final JTextField typeField = new JTextField();
    private final JTextField rentField = new JTextField();
    private final JTextArea outputArea = new JTextArea(6, 30);
    private final RentalPropertyService service = new RentalPropertyService();

    public TestRentalProperty() {
        super("Rental Property Entry");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));
        form.add(new JLabel("Property ID:"));
        form.add(idField);
        form.add(new JLabel("City:"));
        form.add(cityField);
        form.add(new JLabel("Property Type:"));
        form.add(typeField);
        form.add(new JLabel("Rent:"));
        form.add(rentField);

        JButton addBtn = new JButton("Add Property");
        outputArea.setEditable(false);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(addBtn, BorderLayout.NORTH);
        bottom.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        add(form, BorderLayout.NORTH);
        add(bottom, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);

        // Button action: calls your existing RentalPropertyService
        addBtn.addActionListener((ActionEvent e) -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String city = cityField.getText().trim();
                String type = typeField.getText().trim();
                double rent = Double.parseDouble(rentField.getText().trim());

                RentalPropertyBean bean = new RentalPropertyBean(id, city, type, rent);
                String res = service.addProperty(bean);
                outputArea.append("Result: " + res + "\n");
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "ID must be integer; Rent must be number",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestRentalProperty().setVisible(true));
    }
}
