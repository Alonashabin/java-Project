package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

@SuppressWarnings("serial")
public class ui extends JFrame {

    public ui() {
        setTitle("SareeStore - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // ---------- Main Background Panel ----------
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(40, 60, 40, 60));

        // ---------- Title ----------
        JLabel titleLabel = new JLabel(" SareeStore ", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 36));
        titleLabel.setForeground(new Color(140, 40, 80));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(titleLabel);

        JLabel tagline = new JLabel("Elegance in Every Weave", SwingConstants.CENTER);
        tagline.setFont(new Font("SansSerif", Font.ITALIC, 18));
        tagline.setForeground(new Color(120, 80, 120));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(tagline);
        formPanel.add(Box.createVerticalStrut(40));

        // ---------- Login Label ----------
        JLabel loginLabel = new JLabel("Login to Your Account", SwingConstants.CENTER);
        loginLabel.setFont(new Font("Arial", Font.BOLD, 22));
        loginLabel.setForeground(new Color(80, 60, 90));
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(loginLabel);
        formPanel.add(Box.createVerticalStrut(25));

        // ---------- Username Field ----------
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(userLabel);
        formPanel.add(Box.createVerticalStrut(5));

        JTextField userField = new JTextField();
        userField.setPreferredSize(new Dimension(220, 28)); // ✅ Compact text box
        userField.setMaximumSize(new Dimension(220, 28));
        userField.setBackground(new Color(245, 245, 245));
        userField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        formPanel.add(userField);
        formPanel.add(Box.createVerticalStrut(15));

        // ---------- Password Field ----------
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(passLabel);
        formPanel.add(Box.createVerticalStrut(5));

        JPasswordField passField = new JPasswordField();
        passField.setPreferredSize(new Dimension(220, 28)); // ✅ Compact text box
        passField.setMaximumSize(new Dimension(220, 28));
        passField.setBackground(new Color(245, 245, 245));
        passField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        formPanel.add(passField);
        formPanel.add(Box.createVerticalStrut(25));

        // ---------- Login Button ----------
        JButton loginBtn = new JButton("Login");
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginBtn.setBackground(new Color(153, 102, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setOpaque(true);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginBtn.setPreferredSize(new Dimension(100, 35));
        formPanel.add(loginBtn);
        formPanel.add(Box.createVerticalStrut(20));

        // ---------- Signup Link ----------
        JButton signupLinkBtn = new JButton("Don’t have an account? Sign up here");
        signupLinkBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        signupLinkBtn.setBorderPainted(false);
        signupLinkBtn.setContentAreaFilled(false);
        signupLinkBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        signupLinkBtn.setForeground(new Color(90, 70, 130));
        signupLinkBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        formPanel.add(signupLinkBtn);

        // ---------- Add Form to Center ----------
        mainPanel.add(formPanel);
        add(mainPanel);
        setVisible(true);

        // ---------- Button Actions ----------
        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                // Admin login
                if (username.equalsIgnoreCase("admin") && password.equals("admin123")) {
                    new admin();
                    dispose();
                } else {
                    // Customer login
                    new homePage(username);
                    dispose();
                }
            }
        });

        signupLinkBtn.addActionListener(e -> {
            new signup();
            dispose();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ui::new);
    }
}
