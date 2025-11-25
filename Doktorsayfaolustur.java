import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class Doktorsayfaolustur {

    public static void goster() {

        JFrame frame = new JFrame();
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel Dokadi = new JLabel("Doktor Adi");
        Dokadi.setBounds(150, 50, 200, 50);
        panel.add(Dokadi);

        JTextField Dokadt = new JTextField();
        Dokadt.setBounds(100, 100, 200, 30);
        panel.add(Dokadt);

        JLabel DokSif = new JLabel("Sifre Olustur");
        DokSif.setBounds(150, 150, 200, 30);
        panel.add(DokSif);

        JTextField DokSift = new JTextField();
        DokSift.setBounds(100, 200, 200, 30);
        panel.add(DokSift);

        ((AbstractDocument) DokSift.getDocument()).setDocumentFilter(new DocumentFilter() {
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

        JButton Kayit = new JButton("Kayit");
        Kayit.setBounds(100, 300, 200, 50);
        panel.add(Kayit);

        Kayit.addActionListener(e -> {
            String ad = Dokadt.getText().trim();
            String Sifre = DokSift.getText().trim();

            if (ad.isEmpty() || Sifre.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Lutfen tum alanlari doldurun!");
                return;
            }

            File dosya = new File("Doktorlar.csv");
            boolean kullaniciVar = false;

            if (dosya.exists()) {
                try (Scanner dodosya = new Scanner(dosya)) {
                    while (dodosya.hasNextLine()) {
                        String satir = dodosya.nextLine();
                        String[] parcalar = satir.split(",");
                        if (parcalar.length >= 2) {
                            String adDosya = parcalar[0].trim();
                            if (adDosya.equalsIgnoreCase(ad)) {
                                kullaniciVar = true;
                                break;
                            }
                        }
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Dosya okunurken hata olustu!");
                    return;
                }
            }

            if (kullaniciVar) {
                JOptionPane.showMessageDialog(frame, "Kullanıci zaten kayitli!");
            } else {
                try (FileWriter writer = new FileWriter(dosya, true)) {
                    writer.append(ad + "," + Sifre + "\n");
                    JOptionPane.showMessageDialog(frame, "Kayit basariyla tamamlandi.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Dosyaya yazılırken hata olustu!");
                }
            }
        });

        JButton geriButon1 = new JButton("Onceki sayfa Geri don");
        geriButon1.setBounds(30, 400, 180, 50);
        panel.add(geriButon1);

        geriButon1.addActionListener(e -> {
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panel);
            currentFrame.dispose();
        });

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}
