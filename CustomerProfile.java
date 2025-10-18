package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

@SuppressWarnings("serial")
public class CustomerProfile extends JFrame {

    private String username;
    private JTextField tfName, tfEmail, tfPhone;
    private JTextArea taAddress;
    private JButton btnEdit, btnSave;
    private JLabel lblProfilePic;

    public CustomerProfile(String username) {
        this.username = username;

        setTitle("SareeStore - Customer Profile");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // ---------------- Top Bar ----------------
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel(" Customer Profile ");
        logo.setFont(new Font("Serif", Font.BOLD, 28));
        logo.setForeground(new Color(255, 105, 180));
        topBar.add(logo, BorderLayout.WEST);

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        closeBtn.setBackground(Color.WHITE);
        closeBtn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dispose());
        topBar.add(closeBtn, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // ---------------- Main Panel ----------------
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(30, 150, 50, 150));

        // Profile Picture
        lblProfilePic = new JLabel("Profile Pic", SwingConstants.CENTER);
        lblProfilePic.setPreferredSize(new Dimension(150, 150));
        lblProfilePic.setMaximumSize(new Dimension(150, 150));
        lblProfilePic.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        lblProfilePic.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblProfilePic);
        mainPanel.add(Box.createVerticalStrut(30));

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 2, 20, 20));
        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Name:"));
        tfName = new JTextField();
        tfName.setEditable(false);
        tfName.setBackground(new Color(245, 245, 245));
        formPanel.add(tfName);

        formPanel.add(new JLabel("Email:"));
        tfEmail = new JTextField();
        tfEmail.setEditable(false);
        tfEmail.setBackground(new Color(245, 245, 245));
        formPanel.add(tfEmail);

        formPanel.add(new JLabel("Phone:"));
        tfPhone = new JTextField();
        tfPhone.setEditable(false);
        tfPhone.setBackground(new Color(245, 245, 245));
        formPanel.add(tfPhone);

        formPanel.add(new JLabel("Address:"));
        taAddress = new JTextArea();
        taAddress.setEditable(false);
        taAddress.setBackground(new Color(245, 245, 245));
        taAddress.setLineWrap(true);
        taAddress.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(taAddress);
        formPanel.add(addressScroll);

        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(30));

        // Buttons Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);

        btnEdit = new JButton("Edit");
        btnEdit.setFont(new Font("Arial", Font.BOLD, 16));
        btnEdit.setBackground(new Color(255, 105, 180));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFocusPainted(false);
        btnEdit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnSave = new JButton("Save");
        btnSave.setFont(new Font("Arial", Font.BOLD, 16));
        btnSave.setBackground(new Color(65, 105, 225));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSave.setEnabled(false);

        btnPanel.add(btnEdit);
        btnPanel.add(Box.createHorizontalStrut(20));
        btnPanel.add(btnSave);

        mainPanel.add(btnPanel);

        add(mainPanel, BorderLayout.CENTER);

        // ---------------- Actions ----------------
        btnEdit.addActionListener(e -> enableEditing(true));
        btnSave.addActionListener(e -> saveProfile());

        loadProfileData();

        setVisible(true);
    }

    private void enableEditing(boolean enable) {
        tfName.setEditable(enable);
        tfEmail.setEditable(enable);
        tfPhone.setEditable(enable);
        taAddress.setEditable(enable);
        btnSave.setEnabled(enable);
        btnEdit.setEnabled(!enable);
    }

    private void saveProfile() {
        JOptionPane.showMessageDialog(this, "Profile saved successfully!");
        enableEditing(false);
    }

    private void loadProfileData() {
        // Mock data, can load from DB
        tfName.setText(username);
        tfEmail.setText(username.toLowerCase() + "@example.com");
        tfPhone.setText("9876543210");
        taAddress.setText("123, Main Street\nCity, Country");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerProfile("Alona Shabin"));
    }
}
