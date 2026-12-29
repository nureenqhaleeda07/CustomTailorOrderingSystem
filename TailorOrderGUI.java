import java.awt.*;
import java.io.*;
import java.text.DecimalFormat;
import javax.swing.*;

public class TailorOrderGUI extends JFrame {
    private GreetingPanel greetingPanel;
    private GarmentPanel garmentPanel;
    private FabricPanel fabricPanel;
    private AddOnPanel addOnPanel;
    private MeasurementPanel measurements;
    private CalculationReceipt calculator;

    private JButton calcButton, saveButton, resetButton, exitButton;
    private String lastReceipt = "";

    public TailorOrderGUI() {
        calculator = new CalculationReceipt();

        setTitle("Custom Tailor Ordering System");
        setSize(950, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        setJMenuBar(buildMenuBar());

        greetingPanel = new GreetingPanel();
        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(buildToolBar(), BorderLayout.NORTH);
        topContainer.add(greetingPanel, BorderLayout.SOUTH);
        add(topContainer, BorderLayout.NORTH);

        garmentPanel = new GarmentPanel();
        fabricPanel = new FabricPanel();
        addOnPanel = new AddOnPanel();
        measurements = new MeasurementPanel();

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centerPanel.add(garmentPanel);
        centerPanel.add(fabricPanel);
        centerPanel.add(addOnPanel);
        centerPanel.add(measurements);
        add(centerPanel, BorderLayout.CENTER);

        add(buildButtonPanel(), BorderLayout.SOUTH);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                confirmExit();
            }
        });
    }

    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem newOrderItem = new JMenuItem("New Order");
        JMenuItem exitItem = new JMenuItem("Exit");
        newOrderItem.addActionListener(e -> resetForm());
        exitItem.addActionListener(e -> confirmExit());
        fileMenu.add(newOrderItem);
        fileMenu.add(exitItem);

        JMenu ordersMenu = new JMenu("Orders");
        JMenuItem saveItem = new JMenuItem("Save Receipt");
        JMenuItem viewHistoryItem = new JMenuItem("View Order History");
        saveItem.addActionListener(e -> saveReceiptToFile());
        viewHistoryItem.addActionListener(e -> viewOrderHistory());
        ordersMenu.add(saveItem);
        ordersMenu.add(viewHistoryItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About System");
        JMenuItem pricingItem = new JMenuItem("Pricing Guide");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Custom Tailor Ordering System\nDFDS 2553 Object-Oriented Programming",
                "About System",
                JOptionPane.INFORMATION_MESSAGE));
        pricingItem.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "SST Rate: 6%\nGarment, Fabric & Add-On prices are shown on each panel.",
                "Pricing Guide",
                JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);
        helpMenu.add(pricingItem);

        menuBar.add(fileMenu);
        menuBar.add(ordersMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    private JToolBar buildToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton tbCalc = new JButton("Calculate");
        JButton tbSave = new JButton("Save");
        JButton tbReset = new JButton("Reset");

        tbCalc.addActionListener(e -> calculateOrder());
        tbSave.addActionListener(e -> saveReceiptToFile());
        tbReset.addActionListener(e -> resetForm());

        toolBar.add(tbCalc);
        toolBar.addSeparator();
        toolBar.add(tbSave);
        toolBar.addSeparator();
        toolBar.add(tbReset);

        return toolBar;
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));

        calcButton = new JButton("Calculate");
        saveButton = new JButton("Save Receipt");
        resetButton = new JButton("Reset");
        exitButton = new JButton("Exit");

        calcButton.addActionListener(e -> calculateOrder());
        saveButton.addActionListener(e -> saveReceiptToFile());
        resetButton.addActionListener(e -> resetForm());
        exitButton.addActionListener(e -> confirmExit());

        panel.add(calcButton);
        panel.add(saveButton);
        panel.add(resetButton);
        panel.add(exitButton);

        return panel;
    }

    private void calculateOrder() {
        try {
            if (!measurements.validateInputs()) {
                return;
            }

            String garmentName = garmentPanel.getSelectedGarment();
            if (garmentName == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Sila pilih pakaian yang spesifik (Kurung / Kebaya) terlebih dahulu!",
                        "Garment Selection Required",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String customerName = measurements.getCustomerName();
            String measurementDetails = "Shoulder: " + measurements.getShoulder() + " in\n"
                    + "Chest   : " + measurements.getChest() + " in\n"
                    + "Waist   : " + measurements.getWaist() + " in\n"
                    + "Length  : " + measurements.getLength() + " in";

            double garmentPrice = garmentPanel.getGarmentCost();
            String fabricName = fabricPanel.getSelectedFabric();
            double fabricPrice = fabricPanel.getFabricCost();
            String addOnDetails = addOnPanel.getAddOnDetails();
            double addOnPrice = addOnPanel.getAddOnCost();

            if (!calculator.validateCustomerName(customerName) ||
                !calculator.validatePrices(garmentPrice, fabricPrice, addOnPrice)) {
                return;
            }

            calculator.showReceipt(
                    customerName,
                    garmentName, garmentPrice,
                    fabricName, fabricPrice,
                    addOnDetails, addOnPrice,
                    measurementDetails);

            double subtotal = calculator.calculateSubtotal(garmentPrice, fabricPrice, addOnPrice);
            double sst = calculator.calculateSST(subtotal);
            double grandTotal = calculator.calculateGrandTotal(subtotal, sst);
            DecimalFormat df = new DecimalFormat("0.00");

            lastReceipt = "       CUSTOM TAILOR ORDERING SYSTEM\n"
                    + "------------------------------------------\n"
                    + "Customer Name: " + customerName.trim() + "\n"
                    + "------------------------------------------\n"
                    + "CUSTOMER MEASUREMENTS\n"
                    + measurementDetails + "\n"
                    + "------------------------------------------\n"
                    + "ORDER DETAILS\n"
                    + garmentName + " : RM " + df.format(garmentPrice) + "\n"
                    + fabricName + " : RM " + df.format(fabricPrice) + "\n"
                    + addOnDetails + "\n"
                    + "Add-On Total : RM " + df.format(addOnPrice) + "\n"
                    + "------------------------------------------\n"
                    + "Subtotal : RM " + df.format(subtotal) + "\n"
                    + "SST (6%) : RM " + df.format(sst) + "\n"
                    + "Grand Total : RM " + df.format(grandTotal) + "\n"
                    + "------------------------------------------\n"
                    + "       Thank You For Your Order!\n";

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error calculating order: " + ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveReceiptToFile() {
        if (lastReceipt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please click Calculate first before saving.", "No Receipt", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("orders.txt", true))) {
            writer.write(lastReceipt);
            writer.newLine();
            JOptionPane.showMessageDialog(this, "Receipt saved to orders.txt successfully.", "Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to save file: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewOrderHistory() {
        File file = new File("orders.txt");
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "No saved orders found yet.", "Order History", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            JTextArea area = new JTextArea(content.toString(), 18, 40);
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Order History", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading order history: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        try {
            garmentPanel.clearSelection();
            fabricPanel.clearSelection();
            addOnPanel.clearSelection();
            measurements.clearFields();
            lastReceipt = "";
            JOptionPane.showMessageDialog(this, "Order form has been reset.", "Reset", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error resetting form: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void confirmExit() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit Confirmation", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TailorOrderGUI().setVisible(true));
    }
}