import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;

public class RANDEVUAL {

    public static void goster() {

        JFrame frame = new JFrame("RANDEVU AL");
        frame.setSize(800, 600);

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        JLabel ad = new JLabel("Adi Soyadi");
        ad.setBounds(50, 50, 200, 20);
        panel.add(ad);

        JLabel Tc = new JLabel("TC Kimlik Numara");
        Tc.setBounds(50, 100, 200, 20);
        panel.add(Tc);

        JTextField adf = new JTextField(30);
        adf.setBounds(180, 50, 200, 25);
        panel.add(adf);

        JTextField Tc1 = new JTextField(30);
        Tc1.setBounds(180, 100, 200, 25);
        panel.add(Tc1);

        ((AbstractDocument) Tc1.getDocument()).setDocumentFilter(new DocumentFilter() {
            private boolean isNumeric(String text) {
                return text.matches("\\d*");
            }

            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                if (isNumeric(string)) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if (isNumeric(text)) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        JLabel BEyin = new JLabel("Poliklinigi BOLUMLERI SEC  ");
        BEyin.setBounds(50, 250, 200, 30);
        panel.add(BEyin);

        String[] poliklinikb = { "Beyin Cerrahi Poliklinigi", "Dahiliye Poliklinigi", "ONkoloji Poliklinigi " };
        JComboBox<String> polikliBox = new JComboBox<>(poliklinikb);
        polikliBox.setBounds(220, 250, 200, 30);
        panel.add(polikliBox);

        final String[] secilenDoktor = { "" };

        JButton DOK = new JButton("DOKTOR SEC");
        DOK.setBounds(450, 250, 130, 30);
        panel.add(DOK);
        DOK.addActionListener(e -> {
            int idx = polikliBox.getSelectedIndex();
            Object[] doktorlar = new Object[0];
            if (idx == 0) {
                doktorlar = new Object[] { "Dr.Ahmer Yilamz", "Dr.Ayse Demir", "Dr. Mehmet kaya" };
            } else if (idx == 1) {
                doktorlar = new Object[] { "OP. Dr. Emre GokAlp", "Dr. Eren Ekrken", "Uz.Dr.Nurdan Tozum" };
            } else if (idx == 2) {
                doktorlar = new Object[] { "UZm.Dr Alper Ozkan", "Dr. Haluk Benan", "Uz.Dr.levent Tozum" };
            }

            int secenek = JOptionPane.showOptionDialog(frame, "Doktor Sec", "Doktor Sec",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, doktorlar, doktorlar[0]);

            if (secenek >= 0) {
                secilenDoktor[0] = doktorlar[secenek].toString();
                JOptionPane.showMessageDialog(frame, "Doktorun secildi: " + secilenDoktor[0]);
            }
        });

        JLabel DOGUMTARIHI = new JLabel("DOGUMTARIHI");
        DOGUMTARIHI.setBounds(50, 150, 200, 30);
        panel.add(DOGUMTARIHI);

        String[] gun = new String[31];
        for (int i = 0; i < 31; i++)
            gun[i] = String.valueOf(i + 1);
        JComboBox<String> gunBox = new JComboBox<>(gun);
        gunBox.setBounds(150, 150, 50, 30);
        panel.add(gunBox);

        String[] ay = { "OCAK", "SUBAT", "MART", "NISAN", "MAYIS", "HAZIRAN", "TEMMUZ ", "AGUSTOS ", "EYLUL",
                "EKIM", "KASIM ", "ARALiK" };
        JComboBox<String> ayBox = new JComboBox<>(ay);
        ayBox.setBounds(220, 150, 80, 30);
        panel.add(ayBox);

        int yi = 75;
        String[] yil = new String[yi];
        int baslangicYili = 2025;
        for (int i = 0; i < yi; i++)

            yil[i] = String.valueOf(baslangicYili - i);
        JComboBox<String> yilBox = new JComboBox<>(yil);
        yilBox.setBounds(320, 150, 80, 30);
        panel.add(yilBox);

        JLabel RTarihi = new JLabel("Randevu Saati ");
        RTarihi.setBounds(50, 200, 200, 30);
        panel.add(RTarihi);

        String[] Saat = new String[8];
        for (int i = 0; i < 8; ++i)
            Saat[i] = String.valueOf(i + 9);
        JComboBox<String> SaatBox = new JComboBox<>(Saat);
        SaatBox.setBounds(150, 200, 50, 30);
        panel.add(SaatBox);

        String[] Dakika = new String[60];
        for (int i = 0; i < 60; ++i)

            Dakika[i] = String.format(Locale.ENGLISH, "%02d", i);
        JComboBox<String> DakikaBox = new JComboBox<>(Dakika);
        DakikaBox.setBounds(220, 200, 50, 30);
        panel.add(DakikaBox);

        String[] Tablukounulari = { "Ad Soyadi", "TC", "Dogum Tarihi", "Saat", "Poliklinik", "Doktor" };
        DefaultTableModel model = new DefaultTableModel(Tablukounulari, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tablo = new JTable(model);
        tablo.getTableHeader().setReorderingAllowed(false); // kulanci tarafinden sutun distrime engeler

        JScrollPane pane = new JScrollPane(tablo);
        pane.setBounds(50, 300, 680, 120);
        panel.add(pane);

        JButton RandevuAl = new JButton("Randevu AL");
        RandevuAl.setBounds(220, 450, 200, 38);
        panel.add(RandevuAl);
        RandevuAl.addActionListener(e -> {
            String isim = adf.getText().trim();
            String tc = Tc1.getText().trim();
            String dogumTarihi = gunBox.getSelectedItem() + "/" + ayBox.getSelectedItem() + "/"
                    + yilBox.getSelectedItem();
            String saat = SaatBox.getSelectedItem() + ":" + DakikaBox.getSelectedItem();
            String bolum = (String) polikliBox.getSelectedItem();

            if (isim.isEmpty() || tc.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Ad veya TC bos olamaz!");
                return;
            }
            for (int i = 0; i < model.getRowCount(); i++) { // getRowCount
                // Veri kontrolü yapmak (örneğin, aynı saatte başka randevu var mı diye bakmak)
                // için kullanılır.
                String mevcutSaat = (String) model.getValueAt(i, 3);
                if (mevcutSaat.equals(saat)) {
                    JOptionPane.showMessageDialog(frame, "Bu saatte zaten bir randevu var!");
                    return;
                }
            }

            if (secilenDoktor[0].isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Lutfen doktor secin!");
                return;
            }

            File dosya = new File("randevu.csv");
            if (dosya.exists()) {
                try (Scanner scanner = new Scanner(dosya)) {
                    while (scanner.hasNextLine()) {
                        String satir = scanner.nextLine();
                        String[] parcalar = satir.split(",");

                        if (parcalar.length >= 6 && parcalar[3].trim().equals(saat)
                                && parcalar[4].trim().equals(bolum)
                                && parcalar[5].trim().equals(secilenDoktor[0])) {
                            JOptionPane.showMessageDialog(frame, "Bu doktorun bu saatte zaten randevusu var!");
                            return;
                        }
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Dosya okunurken hata olustu!");
                }
            }

            model.addRow(new Object[] { isim, tc, dogumTarihi, saat, bolum, secilenDoktor[0] });

            try {
                boolean dosyaYok = !dosya.exists();
                FileWriter writer = new FileWriter(dosya, true);
                if (dosyaYok) {
                    writer.append("Ad Soyad,TC,Dogum Tarihi,Saat,Poliklinik,Doktor\n");
                }
                writer.append(
                        isim + "," + tc + "," + dogumTarihi + "," + saat + "," + bolum + "," + secilenDoktor[0] + "\n");
                writer.close();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Dosya yazilirken hata olustu!");
            }
        });

        JButton geriButon = new JButton("Onceki Sayfaya Geri don");
        geriButon.setBounds(10, 500, 180, 50);
        panel.add(geriButon);

        geriButon.addActionListener(e -> {
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panel);
            currentFrame.dispose();

        });

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
