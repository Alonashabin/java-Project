package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class productPage extends JFrame {

    private JLabel lblImage, lblName, lblPrice;
    private JTextArea taDescription;

    public productPage(String name, String price, String imagePath, String descriptionText) {
        setTitle("Product Details");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBackground(Color.WHITE);

        // ---------- Main Container ----------
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(Color.WHITE);
        container.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------- Inner Panel (Left Image + Right Info) ----------
        JPanel innerPanel = new JPanel(new GridBagLayout());
        innerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.BOTH;

        // ---------- LEFT SIDE: Product Image ----------
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
        lblImage = new JLabel(new ImageIcon(scaledImage));
        lblImage.setHorizontalAlignment(SwingConstants.CENTER);
        lblImage.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 2));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.4;
        gbc.weighty = 1.0;
        innerPanel.add(lblImage, gbc);

        // ---------- RIGHT SIDE: Product Info ----------
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);

        lblName = new JLabel(name);
        lblName.setFont(new Font("Serif", Font.BOLD, 30));
        lblName.setForeground(new Color(128, 0, 64));
        lblName.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(lblName);
        infoPanel.add(Box.createVerticalStrut(20));

        lblPrice = new JLabel("₹" + price);
        lblPrice.setFont(new Font("Arial", Font.BOLD, 26));
        lblPrice.setForeground(new Color(255, 69, 0));
        lblPrice.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(lblPrice);
        infoPanel.add(Box.createVerticalStrut(20));

        taDescription = new JTextArea(descriptionText);
        taDescription.setLineWrap(true);
        taDescription.setWrapStyleWord(true);
        taDescription.setEditable(false);
        taDescription.setFont(new Font("Arial", Font.PLAIN, 16));
        taDescription.setBackground(new Color(255, 250, 252));

        JScrollPane descScroll = new JScrollPane(taDescription);
        descScroll.setPreferredSize(new Dimension(400, 250));
        descScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        descScroll.setBorder(BorderFactory.createTitledBorder("Description"));
        infoPanel.add(descScroll);
        infoPanel.add(Box.createVerticalStrut(20));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton btnAddToCart = new JButton("Add to Cart");
        btnAddToCart.setFont(new Font("Arial", Font.BOLD, 16));
        btnAddToCart.setBackground(new Color(255, 105, 180));
        btnAddToCart.setForeground(Color.WHITE);
        btnAddToCart.setFocusPainted(false);
        btnAddToCart.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton btnBuyNow = new JButton("Buy Now");
        btnBuyNow.setFont(new Font("Arial", Font.BOLD, 16));
        btnBuyNow.setBackground(new Color(65, 105, 225));
        btnBuyNow.setForeground(Color.WHITE);
        btnBuyNow.setFocusPainted(false);
        btnBuyNow.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        buttonPanel.add(btnAddToCart);
        buttonPanel.add(btnBuyNow);
        infoPanel.add(buttonPanel);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.6;
        gbc.weighty = 1.0;
        innerPanel.add(infoPanel, gbc);

        JScrollPane scrollPane = new JScrollPane(innerPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);

        container.add(scrollPane, BorderLayout.CENTER);
        add(container);

        // ---------------- Action Listeners ----------------
        btnBuyNow.addActionListener(e -> {
            // Open Payment Page with product name and price
            new payment(name, price);
        });

        setVisible(true);
    }

    // ---------------- Test View ----------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new productPage(
                "Royal Blue Silk Saree",
                "2999",
                "images/new2.jpg",
                "This elegant Royal Blue Silk Saree features rich zari weaving and a detailed border. Perfect for festive and wedding occasions.\nMaterial: Pure Silk\nBlouse Piece: Included\nCare Instructions: Dry Clean Only"
        ));
    }
}
