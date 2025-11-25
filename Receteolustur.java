import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import javax.swing.text.*;

public class Receteolustur {

    public static void goster() {
        JFrame frame = new JFrame("Recete Olustur");
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel ad = new JLabel("Adi Soyadi");
        ad.setBounds(20, 30, 200, 20);
        ad.setFont(new Font("Tahoma", Font.BOLD, 13));
        panel.add(ad);

        JLabel Tc = new JLabel("TC Numara");
        Tc.setBounds(300, 30, 200, 20);
        panel.add(Tc);
        Tc.setFont(new Font("Tahoma", Font.BOLD, 13));

        JLabel Hstalik = new JLabel("Hastalik ");
        Hstalik.setBounds(20, 100, 200, 20);
        Hstalik.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(Hstalik);

        JLabel ilac = new JLabel("Ilac");
        ilac.setBounds(500, 100, 200, 20);
        ilac.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(ilac);

        JLabel Dokturad = new JLabel("Dokturun adi");
        Dokturad.setBounds(20, 350, 200, 20);
        Dokturad.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(Dokturad);

        JLabel Dokturimz = new JLabel("Dokturun Elektronik imzasi");
        Dokturimz.setBounds(500, 350, 300, 20);
        Dokturimz.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(Dokturimz);

        JTextField adf = new JTextField(30);
        adf.setBounds(20, 50, 200, 25);
        panel.add(adf);

        JTextField Tc1 = new JTextField(30);
        Tc1.setBounds(300, 50, 200, 25);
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

        JTextArea Hastalikf = new JTextArea();
        Hastalikf.setBounds(20, 120, 400, 200);
        panel.add(Hastalikf);
        Hastalikf.setLineWrap(true); // Uzun yazilar yatayda tasmaz, asagi iner.
        Hastalikf.setWrapStyleWord(true); // Kelimeler bolunmeden bir alt satira gece

        JTextArea ilacf = new JTextArea();
        ilacf.setBounds(500, 120, 400, 200);
        ilacf.setLineWrap(true); // Uzun yazilar yatayda tasmaz, asagi iner.
        ilacf.setWrapStyleWord(true); // Kelimeler bolunmeden bir alt satira gecer.
        panel.add(ilacf);

        JTextArea Dokturadf = new JTextArea();
        Dokturadf.setBounds(500, 370, 300, 70);
        panel.add(Dokturadf);
        ilacf.setLineWrap(true); // Uzun yazilar yatayda tasmaz, asagi iner.
        ilacf.setWrapStyleWord(true); // Kelimeler bolunmeden bir alt satira gecer.

        JTextArea Dokturimzf = new JTextArea();
        Dokturimzf.setBounds(20, 370, 300, 70);
        panel.add(Dokturimzf);
        ilacf.setLineWrap(true); // Uzun yazilar yatayda tasmaz, asagi iner.
        ilacf.setWrapStyleWord(true); // Kelimeler bolunmeden bir alt satira gecer.

        JLabel SigortaDu = new JLabel("Sigorta Durumu");
        SigortaDu.setBounds(30, 500, 200, 20);
        SigortaDu.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(SigortaDu);

        JRadioButton sigortaa = new JRadioButton("4A");
        sigortaa.setBounds(30, 550, 200, 20);
        panel.add(sigortaa);

        JRadioButton sigorta1 = new JRadioButton("4B");
        sigorta1.setBounds(30, 570, 200, 20);
        panel.add(sigorta1);

        JRadioButton sigorta2 = new JRadioButton("4C");
        sigorta2.setBounds(30, 590, 200, 20);
        panel.add(sigorta2);

        ButtonGroup Sigortas = new ButtonGroup();
        Sigortas.add(sigortaa);
        Sigortas.add(sigorta1);
        Sigortas.add(sigorta2);

        JCheckBox Sigortali = new JCheckBox("Sigortali");
        Sigortali.setBounds(30, 520, 200, 20);
        panel.add(Sigortali);

        JCheckBox Sigortasiz = new JCheckBox("Sigortasiz");
        Sigortasiz.setBounds(30, 630, 200, 20);
        panel.add(Sigortasiz);

        ButtonGroup sigortaDurum = new ButtonGroup();
        sigortaDurum.add(Sigortali);
        sigortaDurum.add(Sigortasiz);

        JButton kaydet = new JButton("Kaydet");
        kaydet.setBounds(500, 650, 200, 38);
        panel.add(kaydet);

        kaydet.addActionListener(e -> {
            String isim = adf.getText().trim();
            String TC = Tc1.getText().trim();
            String Hastalik = Hastalikf.getText().trim();
            String Ilac = ilacf.getText().trim();
            String doktorAdi = Dokturadf.getText().trim();
            String doktorImza = Dokturimzf.getText().trim();
            String sigortaTip = sigortaa.isSelected() ? "4A"
                    : sigorta1.isSelected() ? "4B" : sigorta2.isSelected() ? "4C" : "";
            String sigortaDurumu = Sigortali.isSelected() ? "Sigortali" : Sigortasiz.isSelected() ? "Sigortasiz" : "";

            if (isim.isEmpty() || TC.isEmpty() || Hastalik.isEmpty() || Ilac.isEmpty() || doktorAdi.isEmpty()
                    || doktorImza.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Lutfen tum alanlari doldurun.");
                return;
            }

            try (FileWriter writer = new FileWriter("recete.csv", true)) {
                writer.append(isim + "," + TC + "," + Hastalik + "," + Ilac + "," + doktorAdi + "," + doktorImza + ","
                        + sigortaTip + "," + sigortaDurumu + "\n");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Dosya yazilirken hata olustu!");
            }

            JOptionPane.showMessageDialog(frame, "Kayit Yaplidi");
        });

        JButton geriButon = new JButton("Onceki sayfa Geri don");
        geriButon.setBounds(10, 700, 180, 50);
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