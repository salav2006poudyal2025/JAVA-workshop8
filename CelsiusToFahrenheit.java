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

public class CelsiusToFahrenheit extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtCelsius;
    private JTextField txtFahrenheit;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CelsiusToFahrenheit frame = new CelsiusToFahrenheit();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public CelsiusToFahrenheit() {
        setTitle("Celsius to Fahrenheit Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Title
        JLabel lblTitle = new JLabel("Celsius to Fahrenheit");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(120, 20, 250, 30);
        contentPane.add(lblTitle);

        // Celsius input
        JLabel lblCelsius = new JLabel("Celsius:");
        lblCelsius.setBounds(80, 90, 100, 25);
        contentPane.add(lblCelsius);

        txtCelsius = new JTextField();
        txtCelsius.setBounds(200, 90, 150, 25);
        contentPane.add(txtCelsius);

        // Fahrenheit output
        JLabel lblFahrenheit = new JLabel("Fahrenheit:");
        lblFahrenheit.setBounds(80, 130, 100, 25);
        contentPane.add(lblFahrenheit);

        txtFahrenheit = new JTextField();
        txtFahrenheit.setBounds(200, 130, 150, 25);
        txtFahrenheit.setEditable(false);
        contentPane.add(txtFahrenheit);

        // Convert button
        JButton btnConvert = new JButton("Convert");
        btnConvert.setBounds(160, 180, 100, 30);
        contentPane.add(btnConvert);

        // Button action
        btnConvert.addActionListener(e -> {
            try {
                double celsius = Double.parseDouble(txtCelsius.getText());
                double fahrenheit = (celsius * 9 / 5) + 32;
                txtFahrenheit.setText(String.valueOf(fahrenheit));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid number",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
