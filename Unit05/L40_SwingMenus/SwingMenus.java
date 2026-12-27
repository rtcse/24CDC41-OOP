import javax.swing.*;
import java.awt.*;
public class SwingMenus {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Menu demo");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JLabel status = new JLabel("Ready",SwingConstants.CENTER);
            JMenuBar bar = new JMenuBar();
            JMenu file = new JMenu("File");
            JMenuItem create = new JMenuItem("New");
            create.setToolTipText("Create a new document");
            create.addActionListener(e -> status.setText("New document"));
            JMenuItem exit = new JMenuItem("Exit");
            exit.setToolTipText("Close the application");
            exit.addActionListener(e -> f.dispose());
            file.add(create); file.add(exit); bar.add(file);
            f.setJMenuBar(bar); f.add(status,BorderLayout.CENTER);
            f.setSize(350,180); f.setLocationRelativeTo(null); f.setVisible(true);
        });
    }
}
