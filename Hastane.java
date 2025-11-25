import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class Hastane {

    public static void main(String[] args) {

        JFrame frame = new JFrame(" Hastane Sistemi");
        frame.setSize(1500, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        // Fotogef eklem icin

        ImageIcon originalIcon = new ImageIcon("imges/Hospita1l-PNG-Picture.png");
        Image image = originalIcon.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(image);
        JLabel imageLabel = new JLabel(resizedIcon);

        // fotogeaf sola kaydir
        frame.add(imageLabel, BorderLayout.WEST);

        frame.setVisible(true);

        // Katmanlı yapı

        // Hosgeldiniz
        JLabel label4 = new JLabel("Rumeli Hastanesi ");
        label4.setBounds(400, 150, 800, 50);
        label4.setFont(new Font("Tahoma", Font.BOLD, 28));
        panel.add(label4);

        // poliklinik bolumleri

        JLabel label3 = new JLabel("Poliklinik Bolumleri");
        label3.setBounds(400, 500, 500, 50);
        label3.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(label3);

        String[] urunBolumu = { "Beyin Cerrahi Poliklinigi", "Dahiliye Poliklinigi", "Onkoloji Poliklinigi" };
        JComboBox<String> urBolumBox = new JComboBox<>(urunBolumu);
        urBolumBox.setFont(new Font("Tahoma", Font.BOLD, 18));
        urBolumBox.setBounds(350, 550, 300, 80);
        panel.add(urBolumBox);
        urBolumBox.addActionListener(e -> {
            int idx = urBolumBox.getSelectedIndex();
            Object[] t = new Object[0];
            if (idx == 0) {
                t = new Object[] { "Dr.Ahmer Yilamz", "Dr.Ayse Demir", "Dr. Mehmet kaya" };

            } else if (idx == 1) {
                t = new Object[] { "OP. Dr. Emre GokAlp", "Dr. Eren Ekrken", "Uz.Dr.Nurdan Tozum" };
            } else if (idx == 2) {
                t = new Object[] { "UZm.Dr Alper Ozkan", "Dr. Haluk Benan", "Uz.Dr.levent Tozum" };
            } else if (idx == 3) {

                return;
            }

            int secenek = JOptionPane.showOptionDialog(frame, "Doktorlarimiz", " Doktorlar Hakinda",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, t, t[0]);

            // Beyin Cerrahi Poliklinigi
            if (secenek != -1 && t[secenek].equals("Dr.Ahmer Yilamz")) {
                String A = "Dr. Ahmer Yilmaz\n" +
                        "----------------------------\n" +
                        "Uzmanlik: Beyin ve Sinir Cerrahisi\n" +
                        "Mezuniyet: Hacettepe Universitesi Tip Fakultesi (2005)\n" +
                        "Deneyim: 15 yil tecrube, 1000+ basarili ameliyat\n" +
                        "Ilgi Alanlari: Omurga cerrahisi, tumor ameliyatlari, travma yonetimi\n" +
                        "Iletisim: ahmer.yilmaz@gmail.com";

                JOptionPane.showMessageDialog(frame, A);
            }

            else if (secenek != -1 && t[secenek].equals("Dr.Ayse Demir")) {
                String A1 = "Dr. Ayse Demir\n" +
                        "----------------------------\n" +
                        "Uzmanlik Dahiliye (İc Hastalıklari)\n" +
                        "Mezuniyet: İstanbul Universitesi Cerrahpasa Tip Fakultesi (2010)\n" +
                        "Deneyim: 13 yil tecrube, ozellikle diyabet ve hipertansiyon uzerine calismalari var\n" +
                        "Ilgi Alanlari: Metabolik hastalıklar, yaslı bakimi, beslenme\n" +
                        "Iletisim: ayse.demir@gmail.com";

                JOptionPane.showMessageDialog(frame, A1);
            }

            if (secenek != -1 && t[secenek].equals("Dr. Mehmet kaya")) {
                String M = "Dr. Mehmet Kaya\n" +
                        "----------------------------\n" +
                        "Uzmanlık: Beyin ve Sinir Cerrahisi\n" +
                        "Mezuniyet: Ege Universitesi Tip Fakultesi (2008)\n" +
                        "Deneyim: 12 yıl tecrube, norolojik travma ve beyin tumorleri zerine uzmanlik\n" +
                        "Ilgi Alanlari: Epilepsi cerrahisi, kafa travmalari, cocuk beyin cerrahisi\n" +
                        "Iletisim: mehmet.kaya@gmail.com";

                JOptionPane.showMessageDialog(frame, M);
            }
            // Dahiliye Poliklinigi

            else if (secenek != -2 && t[secenek].equals("OP. Dr. Emre Goklp")) {
                String E = "OP. Dr. Emre GokAlp\n" +
                        "-------------------------------------\n" +
                        "Uzmanlik: \n" +
                        "Mezuniyet: \n" +
                        "Deneyim: \n" +
                        "Ilgi Alanlari: \n" +
                        "Iletisim:Dr.EmreGokAlp@gmail.com";
                JOptionPane.showMessageDialog(frame, E);
            }

            else if (secenek != -2 && t[secenek].equals("Dr. Eren Erken")) {
                String E1 = "Dr. Haluk Benan \n " +
                        "-------------------------------------\n" +

                        "Uzmanlik: \n" +
                        "Mezuniyet: \n" +
                        "Deneyim: \n" +
                        "Ilgi Alanlari: \n" +
                        "Iletisim:Dr.leventTozum@gmail.com";
                JOptionPane.showMessageDialog(frame, E1);
            }

            else if (secenek != -2 && t[secenek].equals("Uz.Dr.Nurdan Tozum")) {
                String N = " Uz.Dr.Nurdan Tozum \n " +
                        "-------------------------------------\n" +

                        "Uzmanlik: \n" +
                        "Mezuniyet: \n" +
                        "Deneyim: \n" +
                        "Ilgi Alanlari: \n" +
                        "Iletisim:Uz.Dr.Nurdan Tozum@gmail.com";
                JOptionPane.showMessageDialog(frame, N);
            }

            // Onkoloji Poliklinigi

            else if (secenek != -3 && t[secenek].equals("Uz.Dr.levent Tozum")) {
                String l = "Uz.Dr.levent Tozum \n " +
                        "-------------------------------------\n" +
                        "Uzmanlik: \n" +
                        "Mezuniyet: \n" +
                        "Deneyim: \n" +
                        "Ilgi Alanlari: \n" +
                        "Iletisim:Dr.leventTozum@gmail.com";
                JOptionPane.showMessageDialog(frame, l);
            }

            else if (secenek != -3 && t[secenek].equals("Dr. Haluk Benan")) {
                String h = "Dr. Haluk Benan\n " +
                        "-------------------------------------\n" +
                        "Uzmanlik: \n" +
                        "Mezuniyet: \n" +
                        "Deneyim: \n" +
                        "Ilgi Alanlari: \n" +
                        "Iletisim:Dr. Haluk Benan@gmail.com";
                JOptionPane.showMessageDialog(frame, h);
            }

            else if (secenek != -3 && t[secenek].equals("UZm.Dr Alper Ozkan")) {
                String Aa = " UZm.Dr Alper Ozkan\n " +
                        "-------------------------------------\n" +
                        "Uzmanlik: \n" +
                        "Mezuniyet: \n" +
                        "Deneyim: \n" +
                        "Ilgi Alanlari: \n" +
                        "Iletisim:UZm.DrAlperOzkan@gmail.com";
                JOptionPane.showMessageDialog(frame, Aa);
            }

        });

        // hasta

        JButton button = new JButton("Hasta");
        button.setBounds(350, 250, 300, 40);
        button.setFont(new Font("Tahoma", Font.BOLD, 14));

        // hasta bottunu renk distrime

        Color eskirenk12 = button.getBackground();
        button.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(eskirenk12);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        button.addActionListener(e -> {
            HASTA.goster();
        });
        panel.add(button);

        JButton button1 = new JButton("Doktor ");
        button1.setBounds(350, 300, 300, 40);
        button1.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(button1);

        Color eskirenk2 = button1.getBackground();
        button1.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                button1.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                button1.setBackground(eskirenk2);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });
        button1.addActionListener(e -> {
            Doktor.goster();

        });

        JButton button2 = new JButton("Malzeme Tedarigi");
        button2.setBounds(350, 350, 300, 40);
        button2.setFont(new Font("Tahoma", Font.BOLD, 14));

        Color eskirenk1 = button2.getBackground();
        button2.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                button2.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                button2.setBackground(eskirenk1);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        button2.addActionListener(e -> {
            button2.setFont(new Font("Tahoma", Font.BOLD, 14));

            MalzemeTedatrigi.goster();
        });
        panel.add(button2);

        JButton Hastane1 = new JButton("Hastahane Hakinda");
        Hastane1.setBounds(350, 400, 300, 40);
        Hastane1.setFont(new Font("Tahoma", Font.BOLD, 14));
        Hastane1.addActionListener(e -> {

            Hastanehakinde.goster();
        });
        panel.add(Hastane1);

        Color eskirenk3 = Hastane1.getBackground();
        Hastane1.addMouseListener(new MouseListener() {
            public void mouseEntered(MouseEvent e) {
                Hastane1.setBackground(Color.BLUE);
            }

            public void mouseExited(MouseEvent e) {
                Hastane1.setBackground(eskirenk3);
            }

            public void mouseClicked(MouseEvent e) {
            }

            public void mousePressed(MouseEvent e) {
            }

            public void mouseReleased(MouseEvent e) {
            }
        });

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);// pencere kitlesin

        frame.setVisible(true);
    }
}
