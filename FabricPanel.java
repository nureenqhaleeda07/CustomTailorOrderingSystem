import java.awt.*;
import javax.swing.*;

public class FabricPanel extends JPanel {

    public static final double OWN_FABRIC = 0.00;
    public static final double COTTON = 45.00;
    public static final double SATIN_SILK = 65.00;
    public static final double LINEN_WOOL = 85.00;

    private JRadioButton rbOwnFabric;
    private JRadioButton rbCotton;
    private JRadioButton rbSatin;
    private JRadioButton rbLinen;
    private ButtonGroup bg;

    public FabricPanel() {
        setLayout(new GridLayout(4, 1, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Fabric Selection"));

        rbOwnFabric = new JRadioButton("Own Fabric - RM0.00");
        rbCotton = new JRadioButton("Premium Cotton - RM45.00");
        rbSatin = new JRadioButton("Silk / Satin - RM65.00");
        rbLinen = new JRadioButton("Linen / Wool - RM85.00");

        bg = new ButtonGroup();
        bg.add(rbOwnFabric);
        bg.add(rbCotton);
        bg.add(rbSatin);
        bg.add(rbLinen);

        rbOwnFabric.setSelected(true);

        add(rbOwnFabric);
        add(rbCotton);
        add(rbSatin);
        add(rbLinen);
    }

    public double getFabricCost() {
        if (rbCotton.isSelected()) {
            return COTTON;
        } else if (rbSatin.isSelected()) {
            return SATIN_SILK;
        } else if (rbLinen.isSelected()) {
            return LINEN_WOOL;
        }
        return OWN_FABRIC;
    }

    public String getSelectedFabric() {
        if (rbCotton.isSelected()) {
            return "Premium Cotton";
        } else if (rbSatin.isSelected()) {
            return "Silk / Satin";
        } else if (rbLinen.isSelected()) {
            return "Linen / Wool";
        }
        return "Own Fabric";
    }

    public void clearSelection() {
        rbOwnFabric.setSelected(true);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Fabric Selection");
        frame.add(new FabricPanel());
        frame.setSize(350, 220);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}