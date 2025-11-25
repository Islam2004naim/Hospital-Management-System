import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class Doktor {

    public static void goster() {

        JFrame frame = new JFrame("Doktor");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);// bengreye carpi isareti iptal ettmesi icin

        // Panel ayarlanıyor
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);// arka pilan safaf olsun icin
        panel.setBounds(0, 0, 550, 500);

        // eger setBounds kulanirsam //frame.pak() kulanamam

        panel.setBounds(0, 0, 500, 600);
        // Resim hazırlanıyor
        ImageIcon originalIcon = new ImageIcon("imges/doktorsd.png");
        Image image = originalIcon.getImage().getScaledInstance(500, 600, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(image);
        JLabel imageLabel = new JLabel(resizedIcon);
        imageLabel.setBounds(0, 0, 500, 600);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(500, 600));

        layeredPane.add(imageLabel, Integer.valueOf(0));
        layeredPane.add(panel, Integer.valueOf(1));

        JLabel Dokadi = new JLabel("Doktor Adi");
        Dokadi.setBounds(150, 100, 200, 50);
        panel.add(Dokadi);
        Dokadi.setFont(new Font("Tahoma", Font.BOLD, 28));
        Dokadi.setForeground(Color.LIGHT_GRAY);

        JTextField Dokadt = new JTextField();
        Dokadt.setBounds(109, 150, 250, 30);
        panel.add(Dokadt);

        JLabel DokSif = new JLabel("Sifre ");
        DokSif.setBounds(200, 200, 200, 30);
        panel.add(DokSif);
        DokSif.setFont(new Font("Tahoma", Font.BOLD, 28));
        DokSif.setForeground(Color.LIGHT_GRAY);

        JPasswordField DokSift = new JPasswordField();
        DokSift.setBounds(109, 250, 250, 30);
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

        JButton girisyap = new JButton("giris yap");
        girisyap.setBounds(160, 350, 200, 50);
        panel.add(girisyap);

        girisyap.addActionListener(e -> {
            String ad = Dokadt.getText().trim();
            String sifre = new String(DokSift.getPassword()).trim();
            if (ad.isEmpty() || sifre.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Bilgileriniz Ekisik");
                return;
            }

            boolean girisBasarili = false;

            try (BufferedReader reader = new BufferedReader(new FileReader("Doktorlar.csv"))) {
                String satir;
                while ((satir = reader.readLine()) != null) {
                    String[] bilgiler = satir.split(",");
                    if (bilgiler.length == 2 && bilgiler[0].equals(ad) && bilgiler[1].equals(sifre)) {
                        girisBasarili = true;
                        break;
                    }
                }
                if (girisBasarili) {
                    frame.dispose(); // Giriş başarılıysa bu sayfayı kapat
                    Doktorsayfa.goster();

                    // burada başka sayfa açılabilir
                } else {
                    JOptionPane.showMessageDialog(frame, "Kullanıci adi veya şifre hatali");
                }

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Hata: " + ex.getMessage());
            }
        });

        JButton Hesapolus = new JButton("Hesap olustur");
        Hesapolus.setBounds(160, 450, 200, 50);
        panel.add(Hesapolus);
        Hesapolus.addActionListener(e -> {
            Doktorsayfaolustur.goster();

        });

        JButton geriButon = new JButton("Onceki sayfa Geri don");
        geriButon.setBounds(30, 30, 180, 50);
        panel.add(geriButon);

        geriButon.addActionListener(e -> {

            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panel);
            currentFrame.dispose();

        });

        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        frame.setContentPane(layeredPane);

    }

}
