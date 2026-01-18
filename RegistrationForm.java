package workshop0105;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class RegistrationForm extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtName;
    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                RegistrationForm frame = new RegistrationForm();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public RegistrationForm() {
        setTitle("User Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 420);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);

        setContentPane(contentPane);

        // Title
        JLabel lblTitle = new JLabel("User Registration Form");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(130, 20, 250, 30);
        contentPane.add(lblTitle);

        // Full Name
        JLabel lblName = new JLabel("Full Name:");
        lblName.setBounds(70, 80, 120, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(220, 80, 180, 25);
        contentPane.add(txtName);

        // Username
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(70, 120, 120, 25);
        contentPane.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(220, 120, 180, 25);
        contentPane.add(txtUsername);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(70, 160, 120, 25);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(220, 160, 180, 25);
        contentPane.add(txtEmail);

        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(70, 200, 120, 25);
        contentPane.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(220, 200, 180, 25);
        contentPane.add(txtPassword);

        // Confirm Password
        JLabel lblConfirmPassword = new JLabel("Confirm Password:");
        lblConfirmPassword.setBounds(70, 240, 120, 25);
        contentPane.add(lblConfirmPassword);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(220, 240, 180, 25);
        contentPane.add(txtConfirmPassword);

        // Register Button
        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(120, 300, 100, 30);
        contentPane.add(btnRegister);

        // Reset Button
        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(260, 300, 100, 30);
        contentPane.add(btnReset);

        // Register Button Action
        btnRegister.addActionListener(e -> {
            String password = new String(txtPassword.getPassword());
            String confirm = new String(txtConfirmPassword.getPassword());

            if (password.equals(confirm)) {
                JOptionPane.showMessageDialog(this,
                        "Registration Successful!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Passwords do not match!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Reset Button Action
        btnReset.addActionListener(e -> {
            txtName.setText("");
            txtUsername.setText("");
            txtEmail.setText("");
            txtPassword.setText("");
            txtConfirmPassword.setText("");
        });
    }
}
