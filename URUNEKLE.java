import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;

public class URUNEKLE {

    public static void goster() {

        JFrame frame = new JFrame("Urun Ekle");
        frame.setSize(500, 700);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        JLabel urunad = new JLabel("URUN ADI ");
        urunad.setBounds(150, 50, 200, 30);
        panel.add(urunad);

        JTextField urunadT = new JTextField();
        urunadT.setBounds(90, 90, 200, 30);
        panel.add(urunadT);

        JLabel urunB = new JLabel("URUNUN Seri Numarasi");
        urunB.setBounds(120, 130, 200, 30);
        panel.add(urunB);

        JTextField urunBT = new JTextField();
        urunBT.setBounds(90, 170, 200, 30);
        panel.add(urunBT);

        JLabel uruns = new JLabel("URUN SON KULLANMA TARIHI");
        uruns.setBounds(90, 200, 250, 30);
        panel.add(uruns);

        String[] gun = new String[31];
        for (int i = 0; i < 31; i++)
            gun[i] = String.valueOf(i + 1);
        JComboBox<String> gunBox = new JComboBox<>(gun);
        gunBox.setBounds(90, 240, 50, 30);
        panel.add(gunBox);

        String[] ay = { "OCAK", "SUBAT", "MART", "NISAN", "MAYIS", "HAZIRAN", "TEMMUZ", "AGUSTOS", "EYLUL",
                "EKIM", "KASIM", "ARALIK" };
        JComboBox<String> ayBox = new JComboBox<>(ay);
        ayBox.setBounds(150, 240, 80, 30);
        panel.add(ayBox);

        String[] yilt = new String[15];
        int yilk = 2025;
        for (int i = 0; i < 15; i++)
            yilt[i] = String.valueOf(i + yilk);
        JComboBox<String> yilBox = new JComboBox<>(yilt);
        yilBox.setBounds(240, 240, 80, 30);
        panel.add(yilBox);

        JLabel urunBa = new JLabel("URUN HANGI BOLUMDE");
        urunBa.setBounds(100, 300, 200, 30);
        panel.add(urunBa);

        String[] urunBolumu = { "Beyin Cerrahi Poliklinigi", "Dahiliye Poliklinigi", "Onkoloji Poliklinigi" };
        JComboBox<String> urBolumBox = new JComboBox<>(urunBolumu);
        urBolumBox.setBounds(100, 350, 200, 30);
        panel.add(urBolumBox);

        JButton Ekle = new JButton("EKLE");
        Ekle.setBounds(100, 480, 200, 30);
        panel.add(Ekle);

        Ekle.addActionListener(e -> {
            String ur = urunadT.getText().trim();
            String Barkod = urunBT.getText().trim();
            String son = gunBox.getSelectedItem() + "/" + ayBox.getSelectedItem() + "/" + yilBox.getSelectedItem();
            String bolum = urBolumBox.getSelectedItem().toString();

            if (ur.isEmpty() || Barkod.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Lutfen tum alanlari  doldurun.");
                return;
            }

            try (FileWriter writer = new FileWriter("urunler.csv", true)) {
                writer.append(ur + "," + Barkod + "," + son + "," + bolum + "\n");
                JOptionPane.showMessageDialog(frame, "Urnun kaydedildi.");
                urunadT.setText("");
                urunBT.setText("");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Dosyaya yazilırken hata olustu!");
            }
        });

        JButton geriButon = new JButton("Onceki sayfa Geri don");
        geriButon.setBounds(30, 550, 180, 50);
        panel.add(geriButon);

        geriButon.addActionListener(e -> {
            ((JFrame) SwingUtilities.getWindowAncestor(panel)).dispose(); // Mevcut sayfaya kapat

            // MalzemeTedatrigi.goster();
        });

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
