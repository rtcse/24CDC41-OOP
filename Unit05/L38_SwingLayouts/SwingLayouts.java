import javax.swing.*;
import java.awt.*;
public class SwingLayouts {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Student form");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel fields = new JPanel(new GridLayout(2,2,8,8));
            fields.add(new JLabel("Name")); fields.add(new JTextField(15));
            fields.add(new JLabel("Roll number")); fields.add(new JTextField(15));
            f.add(new JLabel("Student details", SwingConstants.CENTER),BorderLayout.NORTH);
            f.add(fields, BorderLayout.CENTER);
            f.pack(); f.setLocationRelativeTo(null); f.setVisible(true);
        });
    }
}
