
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HASTA {

    public static void goster() {

        JFrame frame = new JFrame();
        frame.setSize(550, 500);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);// arka pilan safaf olsun icin
        panel.setBounds(0, 0, 550, 500); // foto panle ve button panle korkinati

        // fotograf ekeme
        ImageIcon originalIcon = new ImageIcon("imges/hastam.png");
        Image image = originalIcon.getImage().getScaledInstance(550, 500, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(image);
        JLabel imgeLabel = new JLabel(resizedIcon);
        imgeLabel.setBounds(0, 0, 550, 500);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(500, 500));

        layeredPane.add(imgeLabel, Integer.valueOf(0));

        layeredPane.add(panel, Integer.valueOf(1));

        JButton RANDEVU = new JButton("Randevu Al");
        RANDEVU.setBounds(150, 150, 250, 50);
        panel.add(RANDEVU);

        Color EskiR = RANDEVU.getBackground();
        RANDEVU.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                RANDEVU.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                RANDEVU.setBackground(EskiR);
            }
        });
        RANDEVU.addActionListener(e -> {
            RANDEVUAL.goster();
        });

        JButton RANDEVUSORGULAB = new JButton("RANDEVU SORGULA");
        RANDEVUSORGULAB.setBounds(150, 250, 250, 50);
        panel.add(RANDEVUSORGULAB);

        // button renrgi distrimek icin
        Color eskiRenk = RANDEVUSORGULAB.getBackground();
        RANDEVUSORGULAB.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                RANDEVUSORGULAB.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                RANDEVUSORGULAB.setBackground(eskiRenk);
            }
        });

        RANDEVUSORGULAB.addActionListener(e -> {
            RANDEVUSORGULA.goster();
        });

        JButton geriButon = new JButton("Onceki Sayfaya  Geri don");
        geriButon.setBounds(30, 30, 180, 50);
        panel.add(geriButon);

        geriButon.addActionListener(e -> {
            ((JFrame) SwingUtilities.getWindowAncestor(panel)).dispose(); // Mevcut sayfaya kapat

        });

        frame.setResizable(false);
        frame.setLocationRelativeTo(null);// penceryi ortada olamsi icin
        frame.setContentPane(layeredPane);
        frame.setVisible(true);

    }
}
