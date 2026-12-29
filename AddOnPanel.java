
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddOnPanel extends JPanel {

    // Attributes declaration
    private JCheckBox embroidery;
    private JCheckBox buttons;
    private JCheckBox lining;
    private JCheckBox express;

    private JLabel totalLabel;

    private double total;

    // Constructor
    public AddOnPanel() {

        // Set layout
        setLayout(new GridLayout(6, 1));

        // Create components
        JLabel title = new JLabel("Additional Services");

        embroidery = new JCheckBox("Custom Embroidery - RM25");
        buttons = new JCheckBox("Exclusive Buttons / Hidden Zip - RM15");
        lining = new JCheckBox("Full Lining - RM30");
        express = new JCheckBox("Express Service - RM20");

        totalLabel = new JLabel("Total Add-On: RM0.00");

        // Add components
        add(title);
        add(embroidery);
        add(buttons);
        add(lining);
        add(express);
        add(totalLabel);

        // Register action listener
        embroidery.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateTotal();
            }
        });

        buttons.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateTotal();
            }
        });

        lining.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateTotal();
            }
        });

        express.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateTotal();
            }
        });
    }

    // Calculate total price
    public void calculateTotal() {

        total = 0;

        if (embroidery.isSelected()) {
            total = total + 25;
        }

        if (buttons.isSelected()) {
            total = total + 15;
        }

        if (lining.isSelected()) {
            total = total + 30;
        }

        if (express.isSelected()) {
            total = total + 20;
        }

        totalLabel.setText("Total Add-On: RM" + String.format("%.2f", total));
    }

    // Main method
    public static void main(String[] args) {

        JFrame frame = new JFrame("Add On Services");

        AddOnPanel panel = new AddOnPanel();

        frame.add(panel);

        frame.setSize(400, 300);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}
