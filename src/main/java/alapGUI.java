import javax.swing.*;

public class alapGUI {
    private JPanel panelMain;
    private JButton gomb;
    private JLabel szoveg;

    public static void main(String[] args) {
        alapGUI gui = new alapGUI();

        JFrame frame = new JFrame("GUI");
        frame.setContentPane(gui.panelMain);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);

    }

    public alapGUI() {
        gomb.addActionListener(e -> {
            if (szoveg.getText().equals("Nyomd meg a gombot!")) {
                szoveg.setText("Megnyomtad a gombot!");
            } else {
                szoveg.setText("Nyomd meg a gombot!");
            }
        });
    }



}
