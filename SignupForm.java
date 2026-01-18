package workshop0105;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class SignupForm extends JFrame {

    private JPanel contentPane;
    private JTextField txtName;
    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new SignupForm().setVisible(true));
    }

    public SignupForm() {
        setTitle("User Sign Up");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10,10,10,10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Sign Up");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(170, 20, 150, 30);
        contentPane.add(lblTitle);

        JLabel lblName = new JLabel("Full Name:");
        lblName.setBounds(80, 80, 100, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(190, 80, 150, 25);
        contentPane.add(txtName);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(80, 120, 100, 25);
        contentPane.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(190, 120, 150, 25);
        contentPane.add(txtUsername);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(80, 160, 100, 25);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(190, 160, 150, 25);
        contentPane.add(txtEmail);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(80, 200, 100, 25);
        contentPane.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(190, 200, 150, 25);
        contentPane.add(txtPassword);

        JButton btnSignup = new JButton("Sign Up");
        btnSignup.setBounds(160, 250, 100, 30);
        contentPane.add(btnSignup);

        // SIGN UP button action → Insert data into database
        btnSignup.addActionListener(e -> {
            String name = txtName.getText();
            String username = txtUsername.getText();
            String email = txtEmail.getText();
            String password = new String(txtPassword.getPassword());

            if(name.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
            } else {
                DBConnection.insertUser(name, username, email, password);
                JOptionPane.showMessageDialog(this, "Sign Up Successful!");
                // Optionally clear fields
                txtName.setText("");
                txtUsername.setText("");
                txtEmail.setText("");
                txtPassword.setText("");
            }
        });
    }
}
