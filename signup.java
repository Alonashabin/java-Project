package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

@SuppressWarnings("serial")
public class signup extends JFrame {

    public signup() {
        setTitle("SareeStore - Sign Up");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(50, 150, 50, 150));
        mainPanel.setBackground(Color.WHITE);

        JLabel storeLabel = new JLabel(" SareeStore ", SwingConstants.CENTER);
        storeLabel.setFont(new Font("Serif", Font.BOLD, 36));
        storeLabel.setForeground(new Color(140, 40, 80));
        storeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(storeLabel);

        JLabel tagline = new JLabel("Grace in Every Drape", SwingConstants.CENTER);
        tagline.setFont(new Font("SansSerif", Font.ITALIC, 18));
        tagline.setForeground(new Color(120, 80, 120));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(tagline);
        mainPanel.add(Box.createVerticalStrut(40));

        JLabel titleLabel = new JLabel("Create Your Account", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(80, 60, 90));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));

        JPanel userPanel = new JPanel(new BorderLayout(8, 8));
        userPanel.setBackground(Color.WHITE);
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JTextField userField = new JTextField();
        userField.setPreferredSize(new Dimension(400, 35));
        userField.setBackground(new Color(245, 245, 245));
        userPanel.add(userLabel, BorderLayout.WEST);
        userPanel.add(userField, BorderLayout.CENTER);
        mainPanel.add(userPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        JPanel passPanel = new JPanel(new BorderLayout(8, 8));
        passPanel.setBackground(Color.WHITE);
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JPasswordField passField = new JPasswordField();
        passField.setPreferredSize(new Dimension(400, 35));
        passField.setBackground(new Color(245, 245, 245));
        passPanel.add(passLabel, BorderLayout.WEST);
        passPanel.add(passField, BorderLayout.CENTER);
        mainPanel.add(passPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        JPanel confirmPanel = new JPanel(new BorderLayout(8, 8));
        confirmPanel.setBackground(Color.WHITE);
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JPasswordField confirmField = new JPasswordField();
        confirmField.setPreferredSize(new Dimension(400, 35));
        confirmField.setBackground(new Color(245, 245, 245));
        confirmPanel.add(confirmLabel, BorderLayout.WEST);
        confirmPanel.add(confirmField, BorderLayout.CENTER);
        mainPanel.add(confirmPanel);
        mainPanel.add(Box.createVerticalStrut(30));

        JButton signUpBtn = new JButton("Sign Up");
        signUpBtn.setFont(new Font("Arial", Font.BOLD, 18));
        signUpBtn.setBackground(new Color(153, 102, 255));
        signUpBtn.setForeground(Color.WHITE);
        signUpBtn.setFocusPainted(false);
        signUpBtn.setOpaque(true);
        signUpBtn.setBorderPainted(false);
        signUpBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(signUpBtn);
        mainPanel.add(btnPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        JButton backToLoginBtn = new JButton("Already have an account? Back to Login");
        backToLoginBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        backToLoginBtn.setBorderPainted(false);
        backToLoginBtn.setContentAreaFilled(false);
        backToLoginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backToLoginBtn.setForeground(new Color(90, 70, 130));
        backToLoginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainPanel.add(backToLoginBtn);

        add(mainPanel);
        setVisible(true);

        signUpBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());
            String confirm = new String(confirmField.getPassword());
            if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!password.equals(confirm)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Welcome, " + username + "! Account created successfully 🎉");
                new homePage(username);
                dispose();
            }
        });

        backToLoginBtn.addActionListener(e -> {
            new ui();
            dispose();
        });
    }
}
