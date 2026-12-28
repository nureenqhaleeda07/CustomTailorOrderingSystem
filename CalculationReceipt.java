import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class CalculationReceipt {

    // Calculate Subtotal
    public double calculateSubtotal(double garmentPrice, double fabricPrice, double addOnPrice) {
        return garmentPrice + fabricPrice + addOnPrice;
    }

    // Calculate 6% SST
    public double calculateSST(double subtotal) {
        return subtotal * 0.06;
    }

    // Calculate Grand Total
    public double calculateGrandTotal(double subtotal, double sst) {
        return subtotal + sst;
    }

    // Input Validation
    public boolean validatePrices(double garmentPrice, double fabricPrice, double addOnPrice) {
        if (garmentPrice < 0 || fabricPrice < 0 || addOnPrice < 0) {

            JOptionPane.showMessageDialog(
                    null,
                    "Price cannot be negative!",
                    "Input Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            return false;
        }

        return true;
    }

    // Customer Name Validation
    public boolean validateCustomerName(String customerName) {

        if (customerName == null || customerName.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Please enter customer name!",
                    "Input Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            return false;
        }

        return true;
    }

    public void showReceipt(String customerName,
            String garmentName, double garmentPrice,
            String fabricName, double fabricPrice,
            String addOnDetails, double addOnPrice,
            String measurementDetails) {

        if (!validateCustomerName(customerName)) {
            return;
        }

        if (!validatePrices(garmentPrice, fabricPrice, addOnPrice)) {
            return;
        }

        double subtotal = calculateSubtotal(
                garmentPrice, fabricPrice, addOnPrice);

        double sst = calculateSST(subtotal);

        double grandTotal = calculateGrandTotal(subtotal, sst);

        DecimalFormat df = new DecimalFormat("0.00");

        String receipt = "       CUSTOM TAILOR ORDERING SYSTEM\n";
        receipt += "------------------------------------------\n";
        receipt += "Customer Name: " + customerName.trim() + "\n";
        receipt += "------------------------------------------\n";

        receipt += "CUSTOMER MEASUREMENTS\n";
        receipt += measurementDetails + "\n";

        receipt += "------------------------------------------\n";
        receipt += "ORDER DETAILS\n";
        receipt += garmentName + " : RM " + df.format(garmentPrice) + "\n";
        receipt += fabricName + " : RM " + df.format(fabricPrice) + "\n";
        receipt += addOnDetails + "\n";
        receipt += "Add-On Total : RM " + df.format(addOnPrice) + "\n";

        receipt += "------------------------------------------\n";
        receipt += "Subtotal : RM " + df.format(subtotal) + "\n";
        receipt += "SST (6%) : RM " + df.format(sst) + "\n";
        receipt += "Grand Total : RM " + df.format(grandTotal) + "\n";
        receipt += "------------------------------------------\n";
        receipt += "       Thank You For Your Order!";

        JOptionPane.showMessageDialog(
                null,
                receipt,
                "Digital Receipt",
                JOptionPane.INFORMATION_MESSAGE);
    }
}