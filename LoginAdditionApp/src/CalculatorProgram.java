import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorProgram {

    public static void main(String[] args) {
        new CalculatorFrame();
    }
}


class LOginFrame extends JFrame implements ActionListener {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    private final String USERNAME = "admin";
    private final String PASSWORD = "1234";

    LOginFrame() {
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
            new CalculatorFrame();   // Open Calculator Window
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password");
        }
    }
}
class CalculatorFrame extends JFrame implements ActionListener {

    private JTextField txtNum1, txtNum2, txtResult;
    private JButton btnAdd, btnSub, btnMul, btnReset;

    CalculatorFrame() {

        setTitle("Simple Calculator");
        setSize(400, 250);
        setLayout(new GridLayout(5, 2, 5, 5));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        add(new JLabel("Enter the First Number:"));
        txtNum1 = new JTextField();
        add(txtNum1);

        add(new JLabel("Enter the Second Number:"));
        txtNum2 = new JTextField();
        add(txtNum2);

        add(new JLabel("Result:"));
        txtResult = new JTextField();
        txtResult.setEditable(false);
        add(txtResult);

        btnAdd = new JButton("Add");
        btnSub = new JButton("Subtract");
        btnMul = new JButton("Multiply");
        btnReset = new JButton("Reset");

        add(btnAdd);
        add(btnSub);
        add(btnMul);
        add(btnReset);


        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnReset.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == btnReset) {
                txtNum1.setText("");
                txtNum2.setText("");
                txtResult.setText("");
                return;
            }

            double num1 = Double.parseDouble(txtNum1.getText());
            double num2 = Double.parseDouble(txtNum2.getText());
            double result = 0;

            if (e.getSource() == btnAdd) {
                result = num1 + num2;
            }
            else if (e.getSource() == btnSub) {
                result = num1 - num2;
            }
            else if (e.getSource() == btnMul) {
                result = num1 * num2;
            }

            txtResult.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }
}