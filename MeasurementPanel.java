import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MeasurementPanel extends JPanel {
    private JTextField txtName;
    private JTextField txtShoulder;
    private JTextField txtChest;
    private JTextField txtWaist;
    private JTextField txtLength;

    public MeasurementPanel() {
        setLayout(new GridLayout(5, 2, 10, 10));
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Customer Details & Measurements (Inches)",
                TitledBorder.LEFT,
                TitledBorder.TOP));

        // 1. Bina JTextField untuk Customer Name dan 4 ukuran badan
        txtName = new JTextField(15);
        txtShoulder = new JTextField(10);
        txtChest = new JTextField(10);
        txtWaist = new JTextField(10);
        txtLength = new JTextField(10);

        // 2. Susun Label & TextField ke dalam Panel
        add(new JLabel("Customer Name:"));
        add(txtName);

        add(new JLabel("Shoulder (in):"));
        add(txtShoulder);

        add(new JLabel("Chest (in):"));
        add(txtChest);

        add(new JLabel("Waist (in):"));
        add(txtWaist);

        add(new JLabel("Length (in):"));
        add(txtLength);

        // 3. Pasang Keyboard Event (KeyListener) untuk sekat huruf pada kotak ukuran
        attachNumericKeyFilter(txtShoulder, "Shoulder");
        attachNumericKeyFilter(txtChest, "Chest");
        attachNumericKeyFilter(txtWaist, "Waist");
        attachNumericKeyFilter(txtLength, "Length");
    }

    // Keyboard Event + Try-Catch (Rubrik Event & Exception Handling)
    private void attachNumericKeyFilter(JTextField field, String fieldName) {
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                try {
                    char c = e.getKeyChar();
                    String currentText = field.getText();

                    if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
                        if (c == '.' && !currentText.contains(".")) {
                            return; // Benarkan satu titik perpuluhan
                        }
                        e.consume(); // Sekat huruf/simbol
                        Toolkit.getDefaultToolkit().beep();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "Ralat input pada " + fieldName + ": " + ex.getMessage(),
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // Input Validation sebelum kira harga (Dipanggil oleh TailorOrderGUI)
    public boolean validateInputs() {
        try {
            String name = txtName.getText().trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Sila masukkan nama pelanggan (Customer Name).");
            }
            if (!name.matches("[a-zA-Z\\s'.-]+")) {
                throw new IllegalArgumentException("Nama pelanggan hanya boleh mengandungi huruf.");
            }

            double shoulder = parseMeasurement(txtShoulder.getText(), "Shoulder");
            double chest = parseMeasurement(txtChest.getText(), "Chest");
            double waist = parseMeasurement(txtWaist.getText(), "Waist");
            double length = parseMeasurement(txtLength.getText(), "Length");

            if (shoulder <= 0 || chest <= 0 || waist <= 0 || length <= 0) {
                throw new IllegalArgumentException("Semua ukuran badan mestilah lebih besar daripada 0 inci.");
            }

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Format ukuran tidak sah! Sila pastikan semua ukuran adalah nombor.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
    }

    private double parseMeasurement(String value, String fieldName) throws NumberFormatException {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Ruangan ukuran " + fieldName + " tidak boleh kosong.");
        }
        return Double.parseDouble(value.trim());
    }

    // Getter methods untuk diambil oleh TailorOrderGUI
    public String getCustomerName() {
        return txtName.getText().trim();
    }

    public double getShoulder() {
        return Double.parseDouble(txtShoulder.getText().trim());
    }

    public double getChest() {
        return Double.parseDouble(txtChest.getText().trim());
    }

    public double getWaist() {
        return Double.parseDouble(txtWaist.getText().trim());
    }

    public double getLength() {
        return Double.parseDouble(txtLength.getText().trim());
    }

    // Reset semua kotak input
    public void clearFields() {
        try {
            txtName.setText("");
            txtShoulder.setText("");
            txtChest.setText("");
            txtWaist.setText("");
            txtLength.setText("");
        } catch (Exception e) {
            System.err.println("Ralat mengosongkan borang: " + e.getMessage());
        }
    }
}