package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class payment extends JFrame {

    private JTextField tfName, tfCardNumber, tfExpiry;
    private JPasswordField pfCVV;
    private JButton btnPay;

    public payment(String productName, String price) {
        setTitle("Payment - " + productName);
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // ---------- Title ----------
        JLabel lblTitle = new JLabel("Payment for " + productName);
        lblTitle.setFont(new Font("Serif", Font.BOLD, 22));
        lblTitle.setForeground(new Color(65, 105, 225));
        lblTitle.setBounds(50, 30, 400, 30);
        add(lblTitle);

        // ---------- Amount ----------
        JLabel lblAmount = new JLabel("Amount: ₹" + price);
        lblAmount.setFont(new Font("Arial", Font.BOLD, 20));
        lblAmount.setForeground(new Color(255, 69, 0));
        lblAmount.setBounds(50, 70, 300, 25);
        add(lblAmount);

        // ---------- Cardholder Name ----------
        JLabel lblName = new JLabel("Cardholder Name:");
        lblName.setBounds(50, 130, 150, 25);
        add(lblName);

        tfName = new JTextField();
        tfName.setBounds(200, 130, 220, 25);
        add(tfName);

        // ---------- Card Number ----------
        JLabel lblCardNumber = new JLabel("Card Number:");
        lblCardNumber.setBounds(50, 180, 150, 25);
        add(lblCardNumber);

        tfCardNumber = new JTextField();
        tfCardNumber.setBounds(200, 180, 220, 25);
        add(tfCardNumber);

        // ---------- Expiry ----------
        JLabel lblExpiry = new JLabel("Expiry (MM/YY):");
        lblExpiry.setBounds(50, 230, 150, 25);
        add(lblExpiry);

        tfExpiry = new JTextField();
        tfExpiry.setBounds(200, 230, 220, 25);
        add(tfExpiry);

        // ---------- CVV ----------
        JLabel lblCVV = new JLabel("CVV:");
        lblCVV.setBounds(50, 280, 150, 25);
        add(lblCVV);

        pfCVV = new JPasswordField();
        pfCVV.setBounds(200, 280, 100, 25);
        add(pfCVV);

        // ---------- Pay Button ----------
        btnPay = new JButton("Pay Now");
        btnPay.setBounds(150, 350, 200, 40);
        btnPay.setBackground(new Color(65, 105, 225));
        btnPay.setForeground(Color.WHITE);
        btnPay.setFont(new Font("Arial", Font.BOLD, 16));
        btnPay.setFocusPainted(false);
        btnPay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add(btnPay);

        // ---------- Pay Button Action ----------
        btnPay.addActionListener(e -> {
            String name = tfName.getText().trim();
            String cardNumber = tfCardNumber.getText().trim();
            String expiry = tfExpiry.getText().trim();
            String cvv = new String(pfCVV.getPassword()).trim();

            // ---------- Abstract String Handling ----------
            if(name.isEmpty() || cardNumber.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // For now, just show success message
            JOptionPane.showMessageDialog(this, "Payment Successful for " + productName + " of ₹" + price + "!");
            dispose();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new payment("Royal Blue Silk Saree", "2999"));
    }
}
