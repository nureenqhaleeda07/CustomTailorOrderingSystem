import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddOnPanel extends JPanel {

    private JCheckBox embroidery;
    private JCheckBox buttons;
    private JCheckBox lining;
    private JCheckBox express;

    private JLabel totalLabel;

    private double total;

    public AddOnPanel() {

        setLayout(new GridLayout(6, 1));
        setBorder(BorderFactory.createTitledBorder("Add-On / Finishing"));

        JLabel title = new JLabel("Additional Services");

        embroidery = new JCheckBox("Custom Embroidery - RM25");
        buttons = new JCheckBox("Exclusive Buttons / Hidden Zip - RM15");
        lining = new JCheckBox("Full Lining - RM30");
        express = new JCheckBox("Express Service - RM20");

        totalLabel = new JLabel("Total Add-On: RM0.00");

        add(title);
        add(embroidery);
        add(buttons);
        add(lining);
        add(express);
        add(totalLabel);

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

    public double getAddOnCost() {
        return total;
    }

    public String getAddOnDetails() {
        StringBuilder sb = new StringBuilder();
        if (embroidery.isSelected()) sb.append("- Custom Embroidery (RM25.00)\n");
        if (buttons.isSelected()) sb.append("- Exclusive Buttons / Hidden Zip (RM15.00)\n");
        if (lining.isSelected()) sb.append("- Full Lining (RM30.00)\n");
        if (express.isSelected()) sb.append("- Express Service (RM20.00)\n");
        return sb.length() == 0 ? "None" : sb.toString().trim();
    }

    public void clearSelection() {
        embroidery.setSelected(false);
        buttons.setSelected(false);
        lining.setSelected(false);
        express.setSelected(false);
        calculateTotal();
    }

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
