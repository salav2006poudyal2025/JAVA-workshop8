package workshop0105;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class SimpleCalculator extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNum1;
    private JTextField txtNum2;
    private JTextField txtResult;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                SimpleCalculator frame = new SimpleCalculator();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Title
        JLabel lblTitle = new JLabel("Simple Calculator");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(130, 20, 200, 30);
        contentPane.add(lblTitle);

        // First Number
        JLabel lblNum1 = new JLabel("First Number:");
        lblNum1.setBounds(60, 80, 120, 25);
        contentPane.add(lblNum1);

        txtNum1 = new JTextField();
        txtNum1.setBounds(200, 80, 150, 25);
        contentPane.add(txtNum1);

        // Second Number
        JLabel lblNum2 = new JLabel("Second Number:");
        lblNum2.setBounds(60, 120, 120, 25);
        contentPane.add(lblNum2);

        txtNum2 = new JTextField();
        txtNum2.setBounds(200, 120, 150, 25);
        contentPane.add(txtNum2);

        // Result
        JLabel lblResult = new JLabel("Result:");
        lblResult.setBounds(60, 160, 120, 25);
        contentPane.add(lblResult);

        txtResult = new JTextField();
        txtResult.setBounds(200, 160, 150, 25);
        txtResult.setEditable(false);
        contentPane.add(txtResult);

        // Buttons
        JButton btnAdd = new JButton("+");
        btnAdd.setBounds(60, 220, 70, 30);
        contentPane.add(btnAdd);

        JButton btnSub = new JButton("-");
        btnSub.setBounds(140, 220, 70, 30);
        contentPane.add(btnSub);

        JButton btnMul = new JButton("*");
        btnMul.setBounds(220, 220, 70, 30);
        contentPane.add(btnMul);

        JButton btnDiv = new JButton("/");
        btnDiv.setBounds(300, 220, 70, 30);
        contentPane.add(btnDiv);

        // Button Actions
        btnAdd.addActionListener(e -> calculate('+'));
        btnSub.addActionListener(e -> calculate('-'));
        btnMul.addActionListener(e -> calculate('*'));
        btnDiv.addActionListener(e -> calculate('/'));
    }

    // Method to perform calculations
    private void calculate(char operator) {
        try {
            double num1 = Double.parseDouble(txtNum1.getText());
            double num2 = Double.parseDouble(txtNum2.getText());
            double result = 0;

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(this,
                                "Cannot divide by zero",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            txtResult.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
