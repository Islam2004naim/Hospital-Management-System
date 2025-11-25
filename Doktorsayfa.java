import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.*;

public class Doktorsayfa {

    public static void goster() {
        JFrame DoktorF = new JFrame("Doktor");
        DoktorF.setSize(500, 600);
        DoktorF.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Panel ayarlanıyor
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);// arka pilan safaf olsun icin
        panel.setBounds(0, 0, 550, 500);

        // eger setBounds kulanirsam //frame.pak() kulanamam

        panel.setBounds(0, 0, 500, 600);
        // Resim hazırlanıyor
        ImageIcon originalIcon1 = new ImageIcon("imges/doktorsd.png");
        Image image = originalIcon1.getImage().getScaledInstance(500, 600, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(image);
        JLabel imageLabel = new JLabel(resizedIcon);
        imageLabel.setBounds(0, 0, 500, 600);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(500, 600));

        layeredPane.add(imageLabel, Integer.valueOf(0));
        layeredPane.add(panel, Integer.valueOf(1));

        // Recete Olustur Butonu

        JButton Receteolus = new JButton("RECETE OLUSTUR");
        Receteolus.setBounds(150, 150, 200, 80);
        panel.add(Receteolus);
        Receteolus.addActionListener(e -> {
            Receteolustur.goster();
        });

        Color eskirenk = Receteolus.getBackground();
        Receteolus.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                Receteolus.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                Receteolus.setBackground(eskirenk);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        // Recete Sorgula Butonu
        JButton ReceteSORGOLA = new JButton("RECETE SORGOLA");
        ReceteSORGOLA.setBounds(150, 350, 200, 80);
        panel.add(ReceteSORGOLA);

        Color eskirenk1 = ReceteSORGOLA.getBackground();
        ReceteSORGOLA.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                ReceteSORGOLA.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                ReceteSORGOLA.setBackground(eskirenk1);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        ReceteSORGOLA.addActionListener(e -> {
            panel.removeAll();

            JLabel ad1 = new JLabel("AD SOYAD");
            ad1.setBounds(200, 50, 300, 30);
            panel.add(ad1);

            JTextField adt = new JTextField();
            adt.setBounds(150, 80, 200, 30);
            panel.add(adt);

            JLabel TCV = new JLabel("TC NUMARA");
            TCV.setBounds(200, 150, 300, 30);
            panel.add(TCV);

            JTextField TCVt = new JTextField();
            TCVt.setBounds(150, 180, 200, 30);
            panel.add(TCVt);

            JLabel DOUMT = new JLabel("Dogum Tarihi");
            DOUMT.setBounds(150, 220, 200, 30);
            panel.add(DOUMT);

            String[] gun = new String[31];
            for (int i = 0; i < 31; i++)
                gun[i] = String.valueOf(i + 1);
            JComboBox<String> gunBox = new JComboBox<>(gun);
            gunBox.setBounds(150, 270, 50, 30);
            panel.add(gunBox);

            String[] ay = { "OCAK", "SUBAT", "MART", "NISAN", "MAYIS", "HAZIRAN", "TEMMUZ", "AGUSTOS", "EYLUL",
                    "EKIM", "KASIM", "ARALiK" };
            JComboBox<String> ayBox = new JComboBox<>(ay);
            ayBox.setBounds(210, 270, 80, 30);
            panel.add(ayBox);

            int yi = 75;
            String[] yil = new String[yi];
            int baslangicYili = 2025;
            for (int i = 0; i < yi; i++)
                yil[i] = String.valueOf(baslangicYili - i);
            JComboBox<String> yilBox = new JComboBox<>(yil);
            yilBox.setBounds(305, 270, 80, 30);
            panel.add(yilBox);

            JButton Sorgula = new JButton("SORGULA");
            Sorgula.setBounds(150, 400, 200, 30);
            panel.add(Sorgula);

            Sorgula.addActionListener(ev -> {
                String ad = adt.getText().trim().toLowerCase();
                String tc = TCVt.getText().trim().toLowerCase();
                File file = new File("recete.csv");

                if (!file.exists()) {
                    JOptionPane.showMessageDialog(panel, "Recete kaydi bulunamadi.");
                    return;
                }

                try (Scanner scanner = new Scanner(file)) {
                    boolean found = false;
                    while (scanner.hasNextLine()) {
                        String line = scanner.nextLine();
                        String[] data = line.split(",");
                        if (data.length >= 6) {
                            String kayitAd = data[0].trim().toLowerCase();
                            String kayitTc = data[1].trim().toLowerCase();
                            if (kayitAd.equals(ad) && kayitTc.equals(tc)) {
                                JOptionPane.showMessageDialog(panel,
                                        "Hasta bulundu:\n" +
                                                "Ad: " + data[0] + "\n" +
                                                "TC: " + data[1] + "\n" +
                                                "Hastalik: " + data[2] + "\n" +
                                                "Ilac: " + data[3] + "\n" +
                                                "Doktor: " + data[4] + "\n" +
                                                "Imza: " + data[5]);
                                found = true;
                                break;
                            }
                        }
                    }
                    if (!found) {
                        JOptionPane.showMessageDialog(panel, "Kayit bulunamadi.");
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(panel, "Dosya okunurken hata olustu.");
                }

            });
            JButton geriBtn = new JButton("Onceki Sayfaya don");
            geriBtn.setBounds(10, 500, 180, 50);
            panel.add(geriBtn);
            geriBtn.addActionListener(ev -> {
                JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panel);
                currentFrame.dispose();

            });

            panel.revalidate();
            panel.repaint();

        });

        JButton geriButon1 = new JButton("Onceki sayfa Geri don");
        geriButon1.setBounds(30, 30, 180, 50);
        panel.add(geriButon1);

        geriButon1.addActionListener(e -> {
            ((JFrame) SwingUtilities.getWindowAncestor(panel)).dispose(); // Mevcut sayfaya kapat

        });

        DoktorF.setVisible(true);
        DoktorF.setLocationRelativeTo(null);
        DoktorF.setResizable(false);
        DoktorF.setContentPane(layeredPane);
    }
}
