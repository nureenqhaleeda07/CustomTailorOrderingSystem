
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class GarmentPanel {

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

    // hover preview
    private static JPanel createOptionRow(
            JRadioButton radioBtn,
            String smallIconPath,
            String previewImgPath,
            String tooltipText,
            JLabel previewTargetLabel) {

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));

        ImageIcon smallIcon = loadScaledIcon(smallIconPath, 24, 24);
        JLabel iconLabel = (smallIcon != null) ? new JLabel(smallIcon) : new JLabel("👗");

        // Remove long tooltip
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

    public static void createFrame() {

        JFrame frame = new JFrame("Garment Selection");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CardLayout layout = new CardLayout();
        frame.setLayout(layout);

        // panel1 - Garment Choice
        JPanel p1 = new JPanel(new BorderLayout(10, 10));

        JLabel p1Preview = new JLabel(
                "Hover pilihan untuk lihat contoh",
                SwingConstants.CENTER);

        p1Preview.setPreferredSize(new Dimension(270, 300));
        p1Preview.setBorder(BorderFactory.createTitledBorder("Pratonton"));

        JPanel p1List = new JPanel(new GridLayout(0, 1, 5, 5));

        JRadioButton bajuKrng = new JRadioButton("Baju Kurung");
        JRadioButton bajuKbya = new JRadioButton("Kebaya");

        ButtonGroup jenis = new ButtonGroup();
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

        JLabel p2Preview = new JLabel(
                "Hover pilihan untuk lihat contoh",
                SwingConstants.CENTER);

        p2Preview.setPreferredSize(new Dimension(270, 300));
        p2Preview.setBorder(BorderFactory.createTitledBorder("Contoh Kurung"));

        JPanel p2List = new JPanel(new GridLayout(0, 1, 5, 5));

        JRadioButton KrngKedah = new JRadioButton("Baju Kurung Kedah");
        JRadioButton KrngPahang = new JRadioButton("Baju Kurung Pahang");
        JRadioButton KrngTB = new JRadioButton("Baju Kurung Teluk Belanga");
        JRadioButton KrngCM = new JRadioButton("Baju Kurung Cekak Musang");

        ButtonGroup kurung = new ButtonGroup();
        kurung.add(KrngKedah);
        kurung.add(KrngPahang);
        kurung.add(KrngTB);
        kurung.add(KrngCM);

        p2List.add(createOptionRow(
                KrngKedah, "/images/kedah_icon.png", "/images/kedah.jpg",
                "Potongan singkat paras pinggul, lengan tiga suku", p2Preview));

        p2List.add(createOptionRow(
                KrngPahang, "/images/pahang_icon.png", "/images/pahang.jpg",
                "Pesak gantung kembang di bahagian bawah", p2Preview));

        p2List.add(createOptionRow(
                KrngTB, "/images/tb_icon.png", "/images/tb.jpg",
                "Leher bulat berjahit tulang belut dengan satu butang", p2Preview));

        p2List.add(createOptionRow(
                KrngCM, "/images/cm_icon.png", "/images/cm.jpg",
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

        JLabel p3Preview = new JLabel(
                "Hover pilihan untuk lihat contoh",
                SwingConstants.CENTER);

        p3Preview.setPreferredSize(new Dimension(270, 300));
        p3Preview.setBorder(BorderFactory.createTitledBorder("Contoh Kebaya"));

        JPanel p3List = new JPanel(new GridLayout(0, 1, 5, 5));

        JRadioButton KbyaSaloma = new JRadioButton("Kebaya Saloma");
        JRadioButton Kbya = new JRadioButton("Kebaya Biasa");
        JRadioButton Kebarung = new JRadioButton("Kebarung");

        ButtonGroup kebaya = new ButtonGroup();
        kebaya.add(KbyaSaloma);
        kebaya.add(Kbya);
        kebaya.add(Kebarung);

        p3List.add(createOptionRow(
                KbyaSaloma, "/images/saloma_icon.png", "/images/saloma.jpg",
                "Potongan klasik era 50-an dengan kain kipas belakang", p3Preview));

        p3List.add(createOptionRow(
                Kbya, "/images/kebayab_icon.png", "/images/kebayab.jpg",
                "Kebaya moden keperangan dengan kain bercorak", p3Preview));

        p3List.add(createOptionRow(
                Kebarung, "/images/kebarung_icon.png", "/images/kebarung.jpg",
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

        // DAFTAR PANEL & EVENT LISTENERS
        frame.add(p1, "MENU");
        frame.add(p2, "KURUNG");
        frame.add(p3, "KEBAYA");

        nextButton.addActionListener(e -> {
            if (bajuKrng.isSelected()) {
                layout.show(frame.getContentPane(), "KURUNG");
            } else if (bajuKbya.isSelected()) {
                layout.show(frame.getContentPane(), "KEBAYA");
            } else {
                JOptionPane.showMessageDialog(
                        frame, "Sila pilih jenis pakaian dahulu!");
            }
        });

        back1.addActionListener(e -> {
            kurung.clearSelection();
            layout.show(frame.getContentPane(), "MENU");
        });

        back2.addActionListener(e -> {
            kebaya.clearSelection();
            layout.show(frame.getContentPane(), "MENU");
        });

        frame.setSize(780, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> GarmentPanel.createFrame());
    }
}
