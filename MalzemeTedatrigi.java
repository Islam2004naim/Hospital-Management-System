import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class MalzemeTedatrigi {

    public static void goster() {

        JFrame MelezemFrame = new JFrame();
        MelezemFrame.setSize(400, 600);
        MelezemFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);// arka pilan safaf olsun icin
        panel.setBounds(0, 0, 400, 600);

        ImageIcon originalIcon = new ImageIcon("imges/melzeme.png");
        Image image = originalIcon.getImage().getScaledInstance(400, 600, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(image);
        JLabel imgeLabel = new JLabel(resizedIcon);
        imgeLabel.setBounds(0, 0, 400, 600);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(500, 500));

        layeredPane.add(imgeLabel, Integer.valueOf(0));

        layeredPane.add(panel, Integer.valueOf(1));

        JButton URUNEKLE1 = new JButton(" URUN EKLE ");
        URUNEKLE1.setBounds(75, 180, 250, 50);
        panel.add(URUNEKLE1);

        Color eskirenk = URUNEKLE1.getBackground();
        URUNEKLE1.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                URUNEKLE1.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                URUNEKLE1.setBackground(eskirenk);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        URUNEKLE1.addActionListener(e -> {
            URUNEKLE.goster();
        });

        JButton uruncikis = new JButton("Urun cikisi ");
        uruncikis.setBounds(75, 400, 250, 55);
        panel.add(uruncikis);

        Color eskirenk1 = uruncikis.getBackground();
        uruncikis.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                uruncikis.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                uruncikis.setBackground(eskirenk1);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        uruncikis.addActionListener(e -> {
            String barkod = JOptionPane.showInputDialog("Urunun barkodunu giriniz:");

            if (barkod != null && !barkod.trim().isEmpty()) {

                JOptionPane.showMessageDialog(null, "urunun cikisi yaplidi: " + barkod);
            } else {
                JOptionPane.showMessageDialog(null, "Barkod girilmedi!");
            }
            panel.add(uruncikis);
        });

        JButton urunm = new JButton("Mevcut Urunler ");
        urunm.setBounds(75, 300, 250, 55);
        panel.add(urunm);

        urunm.addMouseListener(new MouseListener() {
            @Override
            public void mouseEntered(MouseEvent e) {
                urunm.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                urunm.setBackground(eskirenk);

            }

            @Override
            public void mouseClicked(MouseEvent e) {
                throw new UnsupportedOperationException("Not supported yet.");
            }

            @Override
            public void mousePressed(MouseEvent e) {
                throw new UnsupportedOperationException("Not supported yet.");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                throw new UnsupportedOperationException("Not supported yet.");
            }

        });

        urunm.addActionListener(e -> {
            MevcutUrunler.goster();
        });

        JButton geriButon = new JButton("Onceki sayfa Geri don");
        geriButon.setBounds(30, 30, 180, 50);
        panel.add(geriButon);

        geriButon.addActionListener(e -> {
            ((JFrame) SwingUtilities.getWindowAncestor(panel)).dispose(); // Mevcut sayfaya kapat

        });

        MelezemFrame.setResizable(false);
        MelezemFrame.setLocationRelativeTo(null);// penceryi ortada olamsi icin
        MelezemFrame.setContentPane(layeredPane);
        MelezemFrame.setVisible(true);
    }

}
