import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorListProgram {

    public static void main(String[] args) {
        new ColorFrame();
    }
}

//
class ColorFrame extends JFrame implements ActionListener {

    private JList<String> colorList;
    private JButton btnChange;
    private JPanel panel;

    ColorFrame() {

        setTitle("Color Changer");
        setSize(400, 300);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        panel = new JPanel();
        panel.setBackground(Color.WHITE);
        add(panel, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout());


        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        colorList = new JList<>(colors);
        colorList.setVisibleRowCount(4);
        colorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(colorList);
        scrollPane.setPreferredSize(new Dimension(100, 80));

        bottomPanel.add(scrollPane);


        btnChange = new JButton("Change Color");
        bottomPanel.add(btnChange);

        add(bottomPanel, BorderLayout.SOUTH);

        btnChange.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String selectedColor = colorList.getSelectedValue();

        if (selectedColor == null) {
            JOptionPane.showMessageDialog(this, "Please select a color!");
            return;
        }

        switch (selectedColor) {
            case "Red":
                panel.setBackground(Color.RED);
                break;
            case "Green":
                panel.setBackground(Color.GREEN);
                break;
            case "Blue":
                panel.setBackground(Color.BLUE);
                break;
            case "Yellow":
                panel.setBackground(Color.YELLOW);
                break;
        }
    }
}