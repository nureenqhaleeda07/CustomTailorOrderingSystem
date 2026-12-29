import java.awt.*;
import javax.swing.*;

public class GreetingPanel extends JPanel {

    private JLabel titleLabel;
    private JLabel subtitleLabel;

    public GreetingPanel() {
        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(20, 60, 45));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        titleLabel = new JLabel("Custom Tailor Ordering System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);

        subtitleLabel = new JLabel("Bespoke Traditional & Modern Attire | Quality Guaranteed", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 13));
        subtitleLabel.setForeground(new Color(210, 230, 220));

        add(titleLabel, BorderLayout.CENTER);
        add(subtitleLabel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Greeting Panel");
        frame.add(new GreetingPanel());
        frame.setSize(600, 120);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}