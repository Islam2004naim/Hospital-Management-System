
import java.awt.*;
import javax.swing.*;

public class HastanenHAkinda {

    // public static void main(String[] args) {

    public static void goster() {

        JFrame frame = new JFrame("");
        frame.setSize(800, 800);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel label1 = new JLabel("Hastanimize hakinda");
        label1.setBounds(10, 10, 300, 50);
        label1.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(label1);

        JTextArea textArea = new JTextArea(
                "Hastanemiz, 1985 yilinda bir grup bagisci tarafndan kurulmustur.\n" +
                        "Kuruldugu gunden bu yana saglik alaninda kaliteli ve guvenilir hizmet sunmayi amac edinmistir.\n"
                        +
                        "Modern tibbi cihazlarla dontilmis olan hastanemiz,\n" +
                        "uzman doktor kadrosu ve deneyimli saglik personeli ile hastalarina en iyi tedavi imkanlarini saglamaktadir.\n"
                        +
                        "Genis poliklinik hizmetleri,\n" +
                        "acil servis ve ameliyathane olanaklari ile bolgedeki onemli saglik merkezlerinden biri haline gelmistir.");

        textArea.setFont(new Font("Arial", Font.PLAIN, 16));// yazi kutusundaki buytme yazinin

        textArea.setLineWrap(true);// Uzun yazilar yatayda tasmaz, asagi iner. textArea.setWrapStyleWord(true);
        textArea.setWrapStyleWord(true); // Kelimeler bolunmeden bir alt satira gecer.
        textArea.setEditable(false);// kullanici yazi yazamaz.

        textArea.setBorder(BorderFactory.createTitledBorder("Aciklama"));
        textArea.setBounds(10, 50, 550, 200);
        panel.add(textArea);

        JLabel label2 = new JLabel("Kadromuz");
        label2.setBounds(10, 250, 300, 30);
        label2.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(label2);

        // Kadro metni
        JTextArea textArea1 = new JTextArea("");
        textArea1.setFont(new Font("Arial", Font.PLAIN, 16));// yazi buytmek icin
        textArea1.setLineWrap(true);
        textArea1.setWrapStyleWord(true);
        textArea1.setEditable(false);// sadece okunur

        textArea1.setBounds(10, 300, 550, 250);
        panel.add(textArea1);

        panel.add(textArea);
        frame.add(panel);

        frame.setResizable(false);// pencere kitlesin

        frame.setVisible(true);
    }

}
