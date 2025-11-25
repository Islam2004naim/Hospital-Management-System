import java.awt.*;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class RANDEVUSORGULA {

    public static void goster() {
        JFrame frame = new JFrame("Randevu Sorgula");
        frame.setSize(730, 480);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        JLabel labelAd = new JLabel("Ad Soyad:");
        labelAd.setBounds(30, 30, 100, 25);
        panel.add(labelAd);

        JTextField fieldAd = new JTextField();
        fieldAd.setBounds(150, 30, 200, 25);
        panel.add(fieldAd);

        JLabel labelTC = new JLabel("TC Kimlik Numarasi ");
        labelTC.setBounds(30, 70, 200, 25);
        panel.add(labelTC);

        JTextField TC1 = new JTextField();
        TC1.setBounds(150, 70, 200, 25);
        panel.add(TC1);

        ((AbstractDocument) TC1.getDocument()).setDocumentFilter(new DocumentFilter() {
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

        JButton btnSorgula = new JButton("Sorgula");
        btnSorgula.setBounds(430, 50, 120, 30);
        panel.add(btnSorgula);

        String[] kolonlar = { "Ad Soyad", "TC", "Dogum Tarihi", "Saat", "Poliklinik", "Doktor" };
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Kulanci tarafinden tabloya yazimaya engeler
            }
        };
        JTable table = new JTable(model);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 150, 650, 150);
        panel.add(scrollPane);

        btnSorgula.addActionListener(e -> {
            model.setRowCount(0);

            String arananAd = fieldAd.getText().trim().toLowerCase();
            String arananTC = TC1.getText().trim();

            if (arananAd.isEmpty() || arananTC.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Bilgileriniz doldrun");
                return;
            }

            // kayit kontrulu
            File dosya = new File("randevu.csv");
            if (!dosya.exists()) {
                JOptionPane.showMessageDialog(frame, "Kayit  bulunamadi!");
                return;
            }

            try (Scanner scanner = new Scanner(dosya)) {
                boolean eslesenVar = false;
                scanner.nextLine();

                while (scanner.hasNextLine()) {
                    String satir = scanner.nextLine();
                    String[] parcalar = satir.split(",");
                    if (parcalar.length >= 5) {
                        String ad = parcalar[0].trim().toLowerCase();
                        String tc = parcalar[1].trim();

                        if ((arananAd.isEmpty() || ad.contains(arananAd)) &&
                                (arananTC.isEmpty() || tc.equals(arananTC))) {
                            model.addRow(parcalar);
                            eslesenVar = true;
                        }
                    }
                }

                if (!eslesenVar) {
                    JOptionPane.showMessageDialog(frame, " Randevu bulunamadi.");
                }

                // hatta olusmasi

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Dosya okunurken hata olustu!");
            }
        });
        JButton btnIptal = new JButton("RANDEVU IPTAL ET");
        btnIptal.setBounds(300, 310, 200, 30);
        panel.add(btnIptal);
        btnIptal.addActionListener(e -> {
            int seciliSatir = table.getSelectedRow();
            if (seciliSatir == -1) {
                JOptionPane.showMessageDialog(frame, "Lutfen iptal etmek icin bir randevu secin.");
                return;
            }

            String silinecekTC = model.getValueAt(seciliSatir, 1).toString().trim();
            String silinecekSaat = model.getValueAt(seciliSatir, 3).toString().trim();

            File dosya = new File("randevu.csv");
            StringBuilder yeniIcerik = new StringBuilder();

            try (Scanner scanner = new Scanner(dosya)) {
                String header = scanner.nextLine();
                yeniIcerik.append(header).append("\n");

                while (scanner.hasNextLine()) {
                    String satir = scanner.nextLine().trim();
                    String[] parcalar = satir.split(",");

                    // kontrollü: TC ve saat aynıysa bu satır silinir
                    if (parcalar.length >= 4) {
                        String mevcutTC = parcalar[1].trim();
                        String mevcutSaat = parcalar[3].trim();

                        if (mevcutTC.equals(silinecekTC) && mevcutSaat.equals(silinecekSaat)) {
                            continue; // bu satırı atla (sil)
                        }
                    }

                    yeniIcerik.append(satir).append("\n"); // satırı koru
                }

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Dosya okunurken hata olustu!");
                return;
            }

            try (FileWriter writer = new FileWriter(dosya)) {
                writer.write(yeniIcerik.toString());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Dosya yazılırken hata olustu!");
                return;
            }

            model.removeRow(seciliSatir); // tablodan sil
            JOptionPane.showMessageDialog(frame, "Randevu basariyla iptal edildi.");
        });
        JButton geriButon = new JButton("Onceki Sayfaya Geri don");
        geriButon.setBounds(10, 380, 180, 50);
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
