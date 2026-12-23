import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColorProgram {

    public static void main(String[] args) {
        new RGBFrame();
    }
}

class RGBFrame extends JFrame implements ActionListener {

    private JComboBox<Integer> cbRed, cbGreen, cbBlue;
    private JButton btnShow;
    private JPanel panel;

    RGBFrame() {

        setTitle("RGB Color Application");
        setSize(400, 300);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(4, 2, 5, 5));


        Integer[] values = new Integer[256];
        for (int i = 0; i < 256; i++) {
            values[i] = i;
        }

        controlPanel.add(new JLabel("Red:"));
        cbRed = new JComboBox<>(values);
        controlPanel.add(cbRed);


        controlPanel.add(new JLabel("Green:"));
        cbGreen = new JComboBox<>(values);
        controlPanel.add(cbGreen);

        controlPanel.add(new JLabel("Blue:"));
        cbBlue = new JComboBox<>(values);
        controlPanel.add(cbBlue);

        btnShow = new JButton("Show Output");
        controlPanel.add(new JLabel());
        controlPanel.add(btnShow);

        add(controlPanel, BorderLayout.NORTH);


        panel = new JPanel();
        add(panel, BorderLayout.CENTER);

        btnShow.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int r = (Integer) cbRed.getSelectedItem();
        int g = (Integer) cbGreen.getSelectedItem();
        int b = (Integer) cbBlue.getSelectedItem();

        Color color = new Color(r, g, b);
        panel.setBackground(color);
    }
}