import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MevcutUrunler {
    public static void goster() {

        JFrame frame = new JFrame("Mevcut Urunler");
        frame.setSize(650, 450);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        String[] kolonlar = { "Urun Adi", "Barkod", "Son Kullanma Tarihi", "Bolum" };
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.getTableHeader().setReorderingAllowed(false);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 550, 300);
        panel.add(scrollPane);

        File dosya = new File("urunler.csv");
        if (dosya.exists()) {
            try (Scanner scanner = new Scanner(dosya)) {
                while (scanner.hasNextLine()) {
                    String satir = scanner.nextLine();
                    String[] parcalar = satir.split(",");
                    if (parcalar.length >= 4) {
                        model.addRow(parcalar);
                    }
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "Dosya okunurken hata olustu!");
            }

        }

        JButton geriButon = new JButton("Onceki sayfa Geri don");
        geriButon.setBounds(30, 350, 180, 50);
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
