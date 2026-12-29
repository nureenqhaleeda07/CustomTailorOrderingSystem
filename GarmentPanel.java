import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class GarmentPanel extends JPanel {

    // declaration
    private final CardLayout layout = new CardLayout();

    // buttongroup sebagai field supaya boleh diakses oleh getSelectedGarment() &
    // clearSelection()
    private final ButtonGroup jenis = new ButtonGroup();
    private final ButtonGroup kurung = new ButtonGroup();
    private final ButtonGroup kebaya = new ButtonGroup();

    // Radio buttons Menu
    private final JRadioButton bajuKrng = new JRadioButton("Baju Kurung");
    private final JRadioButton bajuKbya = new JRadioButton("Kebaya");

    // Radio buttons Kurung
    private final JRadioButton krngKedah = new JRadioButton("Baju Kurung Kedah (RM 120.00)");
    private final JRadioButton krngPahang = new JRadioButton("Baju Kurung Pahang (RM 140.00)");
    private final JRadioButton krngTB = new JRadioButton("Baju Kurung Teluk Belanga (RM 130.00)");
    private final JRadioButton krngCM = new JRadioButton("Baju Kurung Cekak Musang (RM 150.00)");

    // Radio buttons Kebaya
    private final JRadioButton kbyaSaloma = new JRadioButton("Kebaya Saloma (RM 180.00)");
    private final JRadioButton kbya = new JRadioButton("Kebaya Biasa (RM 160.00)");
    private final JRadioButton kebarung = new JRadioButton("Kebarung (RM 170.00)");

    // Preview labels disimpan supaya boleh di-reset bila clearSelection() dipanggil
    private final JLabel p1Preview = new JLabel("Hover pilihan untuk lihat contoh", SwingConstants.CENTER);
    private final JLabel p2Preview = new JLabel("Hover pilihan untuk lihat contoh", SwingConstants.CENTER);
    private final JLabel p3Preview = new JLabel("Hover pilihan untuk lihat contoh", SwingConstants.CENTER);

    // function garmentpanel
    public GarmentPanel() {
        setLayout(layout);

        // panel1 - Garment Choice
        JPanel p1 = new JPanel(new BorderLayout(10, 10));
        p1Preview.setPreferredSize(new Dimension(270, 300));
        p1Preview.setBorder(BorderFactory.createTitledBorder("Pratonton"));

        JPanel p1List = new JPanel(new GridLayout(0, 1, 5, 5));
        jenis.add(bajuKrng);
        jenis.add(bajuKbya);

        p1List.add(createOptionRow(
                bajuKrng, "/images/kurung_icon.png", "/images/kurung.jpg",
                "Potongan tradisional longgar dan sopan", p1Preview));
        p1List.add(createOptionRow(
                bajuKbya, "/images/kebaya_icon.png", "/images/kebaya.jpg",
                "Potongan mengikut bentuk badan dengan sulaman", p1Preview));

        JPanel p1CenterWrapper = new JPanel(new GridBagLayout());
        GridBagConstraints gbc1 = new GridBagConstraints();
        gbc1.anchor = GridBagConstraints.EAST;
        gbc1.insets = new Insets(0, 0, 0, 10);
        p1CenterWrapper.add(p1List, gbc1);

        p1.add(p1CenterWrapper, BorderLayout.CENTER);
        p1.add(p1Preview, BorderLayout.EAST);

        JPanel p1Bottom = new JPanel();
        JButton nextButton = new JButton("Next >");
        p1Bottom.add(nextButton);
        p1.add(p1Bottom, BorderLayout.SOUTH);

        // panel2 - Specific Options Kurung
        JPanel p2 = new JPanel(new BorderLayout(10, 10));
        p2Preview.setPreferredSize(new Dimension(270, 300));
        p2Preview.setBorder(BorderFactory.createTitledBorder("Contoh Kurung"));

        JPanel p2List = new JPanel(new GridLayout(0, 1, 5, 5));
        kurung.add(krngKedah);
        kurung.add(krngPahang);
        kurung.add(krngTB);
        kurung.add(krngCM);

        p2List.add(createOptionRow(
                krngKedah, "/images/kedah_icon.png", "/images/kedah.jpg",
                "Potongan singkat paras pinggul, lengan tiga suku", p2Preview));
        p2List.add(createOptionRow(
                krngPahang, "/images/pahang_icon.png", "/images/pahang.jpg",
                "Pesak gantung kembang di bahagian bawah", p2Preview));
        p2List.add(createOptionRow(
                krngTB, "/images/tb_icon.png", "/images/tb.jpg",
                "Leher bulat berjahit tulang belut dengan satu butang", p2Preview));
        p2List.add(createOptionRow(
                krngCM, "/images/cm_icon.png", "/images/cm.jpg",
                "Leher berkolar tinggi dengan tiga hingga lima butang", p2Preview));

        JPanel p2CenterWrapper = new JPanel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.anchor = GridBagConstraints.EAST;
        gbc2.insets = new Insets(0, 0, 0, 10);
        p2CenterWrapper.add(p2List, gbc2);

        p2.add(p2CenterWrapper, BorderLayout.CENTER);
        p2.add(p2Preview, BorderLayout.EAST);

        JPanel p2Bottom = new JPanel();
        JButton back1 = new JButton("< Back");
        p2Bottom.add(back1);
        p2.add(p2Bottom, BorderLayout.SOUTH);

        // panel3 - Specific Options Kebaya
        JPanel p3 = new JPanel(new BorderLayout(10, 10));
        p3Preview.setPreferredSize(new Dimension(270, 300));
        p3Preview.setBorder(BorderFactory.createTitledBorder("Contoh Kebaya"));

        JPanel p3List = new JPanel(new GridLayout(0, 1, 5, 5));
        kebaya.add(kbyaSaloma);
        kebaya.add(kbya);
        kebaya.add(kebarung);

        p3List.add(createOptionRow(
                kbyaSaloma, "/images/saloma_icon.png", "/images/saloma.jpg",
                "Potongan klasik era 50-an dengan kain kipas belakang", p3Preview));
        p3List.add(createOptionRow(
                kbya, "/images/kebayab_icon.png", "/images/kebayab.jpg",
                "Kebaya moden keperangan dengan kain bercorak", p3Preview));
        p3List.add(createOptionRow(
                kebarung, "/images/kebarung_icon.png", "/images/kebarung.jpg",
                "Gabungan labuh baju kurung dan belahan hadapan kebaya", p3Preview));

        JPanel p3CenterWrapper = new JPanel(new GridBagLayout());
        GridBagConstraints gbc3 = new GridBagConstraints();
        gbc3.anchor = GridBagConstraints.EAST;
        gbc3.insets = new Insets(0, 0, 0, 10);
        p3CenterWrapper.add(p3List, gbc3);

        p3.add(p3CenterWrapper, BorderLayout.CENTER);
        p3.add(p3Preview, BorderLayout.EAST);

        JPanel p3Bottom = new JPanel();
        JButton back2 = new JButton("< Back");
        p3Bottom.add(back2);
        p3.add(p3Bottom, BorderLayout.SOUTH);

        // daftar panel & event listeners
        add(p1, "MENU"); // baju kurung & kebaya
        add(p2, "KURUNG"); // pilihan kurung
        add(p3, "KEBAYA"); // pilihan kebaya

        nextButton.addActionListener(e -> {
            if (bajuKrng.isSelected()) {
                layout.show(this, "KURUNG");
            } else if (bajuKbya.isSelected()) {
                layout.show(this, "KEBAYA");
            } else {
                JOptionPane.showMessageDialog(this, "Sila pilih jenis pakaian dahulu!");
            }
        });

        // back button
        back1.addActionListener(e -> {
            kurung.clearSelection();
            layout.show(this, "MENU");
        });

        back2.addActionListener(e -> {
            kebaya.clearSelection();
            layout.show(this, "MENU");
        });
    }

    // methods untuk TailorOrderGUI
    // return garment name
    public String getSelectedGarment() {
        if (krngKedah.isSelected())
            return "Baju Kurung Kedah";
        if (krngPahang.isSelected())
            return "Baju Kurung Pahang";
        if (krngTB.isSelected())
            return "Baju Kurung Teluk Belanga";
        if (krngCM.isSelected())
            return "Baju Kurung Cekak Musang";
        if (kbyaSaloma.isSelected())
            return "Kebaya Saloma";
        if (kbya.isSelected())
            return "Kebaya Biasa";
        if (kebarung.isSelected())
            return "Kebarung";
        return null;
    }

    // return harga
    public double getGarmentCost() {
        if (krngKedah.isSelected())
            return 120.00;
        if (krngPahang.isSelected())
            return 140.00;
        if (krngTB.isSelected())
            return 130.00;
        if (krngCM.isSelected())
            return 150.00;
        if (kbyaSaloma.isSelected())
            return 180.00;
        if (kbya.isSelected())
            return 160.00;
        if (kebarung.isSelected())
            return 170.00;
        return 0.00;
    }

    // reset choices
    public void clearSelection() {
        jenis.clearSelection();
        kurung.clearSelection();
        kebaya.clearSelection();

        p1Preview.setIcon(null);
        p1Preview.setText("Hover pilihan untuk lihat contoh");
        p2Preview.setIcon(null);
        p2Preview.setText("Hover pilihan untuk lihat contoh");
        p3Preview.setIcon(null);
        p3Preview.setText("Hover pilihan untuk lihat contoh");

        layout.show(this, "MENU");
    }

    // helper gambar & hover
    private static ImageIcon loadScaledIcon(String path, int width, int height) {
        java.net.URL imgURL = GarmentPanel.class.getResource(path);

        if (imgURL != null) {
            ImageIcon rawIcon = new ImageIcon(imgURL);

            int originalWidth = rawIcon.getIconWidth();
            int originalHeight = rawIcon.getIconHeight();

            double scale = Math.min(
                    (double) width / originalWidth,
                    (double) height / originalHeight);

            int newWidth = (int) (originalWidth * scale);
            int newHeight = (int) (originalHeight * scale);

            Image scaled = rawIcon.getImage().getScaledInstance(
                    newWidth, newHeight, Image.SCALE_SMOOTH);

            return new ImageIcon(scaled);
        }

        return null;
    }

    // pair radio button 24x24 icon
    private static JPanel createOptionRow(
            JRadioButton radioBtn,
            String smallIconPath,
            String previewImgPath,
            String tooltipText,
            JLabel previewTargetLabel) {

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));

        // resize tanpa stretching
        ImageIcon smallIcon = loadScaledIcon(smallIconPath, 24, 24);
        JLabel iconLabel = (smallIcon != null) ? new JLabel(smallIcon) : new JLabel("👗");

        radioBtn.setToolTipText(null);

        ImageIcon previewIcon = loadScaledIcon(previewImgPath, 235, 260);

        radioBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (previewIcon != null) {
                    previewTargetLabel.setText("");
                    previewTargetLabel.setIcon(previewIcon);
                } else {
                    previewTargetLabel.setIcon(null);
                    previewTargetLabel.setText(
                            "<html><center>Contoh:<br><b>"
                                    + radioBtn.getText()
                                    + "</b></center></html>");
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                previewTargetLabel.setIcon(null);
                previewTargetLabel.setText("Hover pilihan untuk lihat contoh");
            }
        });

        row.add(iconLabel);
        row.add(radioBtn);

        return row;
    }

    // test garmentpanel
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Garment Selection");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GarmentPanel());
            frame.setSize(780, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
