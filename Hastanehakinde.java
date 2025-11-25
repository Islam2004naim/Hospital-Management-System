
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Hastanehakinde {

    public static void goster() {

        JFrame frame = new JFrame("");
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        JLabel label1 = new JLabel("Hastanimize hakinda");
        label1.setBounds(150, 50, 300, 50);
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
        textArea.setBounds(100, 100, 550, 200);
        panel.add(textArea);

        JLabel label2 = new JLabel("Kadromuz");
        label2.setBounds(300, 320, 300, 30);
        label2.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(label2);

        String[] columnNames = { "Bulum", "Doktorlar" };
        Object[][] data = {
                { "Beyin Cerrahi", "Dr. Ahmet Yilmaz" },
                { "Beyin Cerrahi", "Dr. Ayse Demir" },
                { "Beyin Cerrahi", "Dr. Mehmet Kaya" },
                { "Dahiliye", "Op. Dr. Emre Gokalp" },
                { "Dahiliye", "Dr. Eren Erken" },
                { "Dahiliye", "Uz. Dr. Nurdan Tozum" },
                { "Onkoloji", "Uzm. Dr. Alper Ozkan" },
                { "Onkoloji", "Dr. Haluk Benan" },
                { "Onkoloji", "Uz. Dr. Levent Tozum" }
        };
        // kulanci tarafinden yazlimamasi salar

        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.getTableHeader().setReorderingAllowed(false); // tabluda suttunler haraketmemesi salar
        table.setRowHeight(40);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

        // إدراج الجدول داخل JScrollPane
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(100, 350, 600, 330);

        panel.add(scrollPane);

        JButton geriButon = new JButton("Onceki sayfa Geri don");
        geriButon.setBounds(30, 700, 180, 50);
        panel.add(geriButon);

        geriButon.addActionListener(e -> {
            ((JFrame) SwingUtilities.getWindowAncestor(panel)).dispose(); // Mevcut sayfaya kapat

        });
        frame.setResizable(false);// pencere kitlesin
        frame.setVisible(true);

        frame.add(panel);
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

    }

}
