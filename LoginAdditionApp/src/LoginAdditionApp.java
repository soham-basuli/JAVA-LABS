import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginAdditionApp {

    public static void main(String[] args) {
        new LoginFrame();
    }
}


class LoginFrame extends JFrame implements ActionListener {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    private final String USERNAME = "admin";
    private final String PASSWORD = "1234";

    LoginFrame() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2, 5, 5));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnLogin = new JButton("Login");
        add(new JLabel());
        add(btnLogin);

        btnLogin.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            dispose();
            new RegistrationFrame();   // Open Registration Form
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password");
        }
    }
}

class RegistrationFrame extends JFrame implements ActionListener {

    private JTextField txtName;
    private JTextArea txtAddress;
    private JRadioButton rbMale, rbFemale;
    private JCheckBox cbJava, cbPython, cbCpp;
    private JButton btnSubmit;

    RegistrationFrame() {

        setTitle("Registration Form");
        setSize(500, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        ImageIcon icon = new ImageIcon("user.png"); // Place image in project folder
        JLabel lblImage = new JLabel(icon);
        lblImage.setHorizontalAlignment(JLabel.CENTER);
        add(lblImage, BorderLayout.NORTH);


        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));


        panel.add(new JLabel("Name:"));
        txtName = new JTextField();
        panel.add(txtName);


        panel.add(new JLabel("Address:"));
        txtAddress = new JTextArea(3, 20);
        panel.add(new JScrollPane(txtAddress));


        panel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);

        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        panel.add(genderPanel);


        panel.add(new JLabel("Skills:"));
        JPanel skillPanel = new JPanel();
        cbJava = new JCheckBox("Java");
        cbPython = new JCheckBox("Python");
        cbCpp = new JCheckBox("C++");

        skillPanel.add(cbJava);
        skillPanel.add(cbPython);
        skillPanel.add(cbCpp);
        panel.add(skillPanel);


        btnSubmit = new JButton("Submit");
        panel.add(new JLabel());
        panel.add(btnSubmit);

        add(panel, BorderLayout.CENTER);

        btnSubmit.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String name = txtName.getText();
        String address = txtAddress.getText();

        String gender = "";
        if (rbMale.isSelected())
            gender = "Male";
        else if (rbFemale.isSelected())
            gender = "Female";

        String skills = "";
        if (cbJava.isSelected())
            skills += "Java ";
        if (cbPython.isSelected())
            skills += "Python ";
        if (cbCpp.isSelected())
            skills += "C++ ";

        JOptionPane.showMessageDialog(this,
                "Registration Successful!\n\nName: " + name +
                        "\nAddress: " + address +
                        "\nGender: " + gender +
                        "\nSkills: " + skills);
    }
}