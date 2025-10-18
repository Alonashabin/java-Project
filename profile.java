package projcet;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

@SuppressWarnings("serial")
public class profile extends JFrame {

    public profile(String username) {
        setTitle("👤 Profile - SareeStore");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // Top Label
        JLabel title = new JLabel("👤 User Profile");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(140, 40, 80));
        title.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(title, BorderLayout.NORTH);

        // Profile Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new EmptyBorder(50, 50, 50, 50));

        JLabel nameLabel = new JLabel("Username: " + username);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 22));
        nameLabel.setForeground(new Color(65, 105, 225));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel emailLabel = new JLabel("Email: " + username.toLowerCase() + "@example.com");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        emailLabel.setForeground(new Color(120, 80, 120));
        emailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton editBtn = new JButton("Edit Profile");
        editBtn.setBackground(new Color(255, 105, 180));
        editBtn.setForeground(Color.WHITE);
        editBtn.setFont(new Font("Arial", Font.BOLD, 16));
        editBtn.setFocusPainted(false);
        editBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        editBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        editBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Profile edit feature coming soon!"));

        infoPanel.add(nameLabel);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(emailLabel);
        infoPanel.add(Box.createVerticalStrut(30));
        infoPanel.add(editBtn);

        add(infoPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}
