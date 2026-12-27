import javax.swing.*;
public class SwingComponents {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Swing component demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel();
            panel.add(new JLabel("Welcome to Java Swing"));
            frame.setContentPane(panel);
            frame.setSize(360,150);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
