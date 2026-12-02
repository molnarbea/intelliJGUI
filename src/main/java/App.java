import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Alap GUI");
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Nyomd meg a gombot!");
        JButton button = new JButton("katt");

        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.addActionListener(e->{
            if (label.getText().equals("Nyomd meg a gombot!")) {
                label.setText("Megnyomtad a gombot!");
                button.setText("reset");
            } else {
                label.setText("Nyomd meg a gombot!");
                button.setText("katt");
            }
        });

        panel.add(Box.createVerticalGlue());
        panel.add(label);
        panel.add(button);
        panel.add(Box.createVerticalGlue());

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
