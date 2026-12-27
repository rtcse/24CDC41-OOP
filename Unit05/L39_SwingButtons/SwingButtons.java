import javax.swing.*;
import java.awt.*;
public class SwingButtons {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Button events");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel p = new JPanel(new FlowLayout());
            JTextField name = new JTextField(12);
            JButton button = new JButton("Greet");
            JLabel message = new JLabel("Enter your name");
            button.addActionListener(e -> message.setText("Hello, " + name.getText() + "!"));
            p.add(name); p.add(button); p.add(message);
            f.add(p); f.pack(); f.setLocationRelativeTo(null); f.setVisible(true);
        });
    }
}
