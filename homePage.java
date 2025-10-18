package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class homePage extends JFrame {

    private String username;
    private List<CartItem> cartItems = new ArrayList<>();

    public homePage(String username) {
        this.username = username;

        setTitle("SareeStore - Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // ---------------- Top Navigation ----------------
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel("SareeStore ");
        logo.setFont(new Font("Serif", Font.BOLD, 30));
        logo.setForeground(new Color(255, 105, 180));
        topBar.add(logo, BorderLayout.WEST);

        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 5));
        navButtons.setBackground(Color.WHITE);
        String[] buttons = {"Home", "Cart", "Profile", "Logout"};
        for (String name : buttons) {
            JButton btn = new JButton(name);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setFocusPainted(false);
            btn.setBackground(Color.WHITE);
            btn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            navButtons.add(btn);

            btn.addActionListener(e -> {
                switch (name) {
                    case "Logout":
                        new ui(); // Go to login page
                        dispose();
                        break;
                    case "Cart":
                        new cart(cartItems); // Go to cart page
                        break;
                    case "Profile":
                        new CustomerProfile(username); // Go to profile page
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, name + " section clicked!");
                }
            });
        }
        topBar.add(navButtons, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // ---------------- Main Panel ----------------
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 50, 50, 50));

        JLabel welcomeLabel = new JLabel("Welcome, " + username + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        welcomeLabel.setForeground(new Color(140, 40, 80));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(welcomeLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // ---------------- Categories ----------------
        mainPanel.add(createCategoryPanel("New Collection", new String[]{
                "images/new1.jpg", "images/new2.jpg", "images/new3.jpg", "images/new4.jpg"
        }, new String[]{
                "Summer Floral Cotton", "Royal Blue Silk", "Golden Banarasi", "Designer Pink Silk"
        }));

        mainPanel.add(createCategoryPanel("Cotton Sarees", new String[]{
                "images/cotton1.jpg", "images/cotton2.jpg", "images/cotton3.jpg"
        }, new String[]{
                "Cotton Saree 1", "Cotton Saree 2", "Cotton Saree 3"
        }));

        mainPanel.add(createCategoryPanel("Silk Sarees", new String[]{
                "images/silk1.jpg", "images/silk2.jpg", "images/silk3.jpg"
        }, new String[]{
                "Silk Saree 1", "Silk Saree 2", "Silk Saree 3"
        }));

        mainPanel.add(createCategoryPanel("Banarasi Sarees", new String[]{
                "images/banarasi1.jpg", "images/banarasi2.jpg", "images/banarasi3.jpg"
        }, new String[]{
                "Banarasi Saree 1", "Banarasi Saree 2", "Banarasi Saree 3"
        }));

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // ---------------- Create Category ----------------
    private JPanel createCategoryPanel(String title, String[] images, String[] names) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(140, 40, 80));
        titleLabel.setBorder(new EmptyBorder(10, 10, 20, 10));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel(new GridLayout(1, names.length, 30, 30));
        cardsPanel.setBackground(Color.WHITE);

        for (int i = 0; i < names.length; i++) {
            cardsPanel.add(createSareeCard(names[i], images[i]));
        }

        panel.add(cardsPanel, BorderLayout.CENTER);
        return panel;
    }

    // ---------------- Create Saree Card ----------------
    private JPanel createSareeCard(String name, String imagePath) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 2));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Image Section
        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        icon = new ImageIcon(img);
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(imageLabel, BorderLayout.CENTER);

        // Name Label
        JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setForeground(new Color(65, 105, 225));
        nameLabel.setBorder(new EmptyBorder(10, 0, 10, 0));
        card.add(nameLabel, BorderLayout.NORTH);

        // Add to Cart Button
        JButton addToCart = new JButton("Add to Cart");
        addToCart.setBackground(new Color(255, 105, 180));
        addToCart.setForeground(Color.WHITE);
        addToCart.setFocusPainted(false);
        addToCart.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addToCart.addActionListener(e -> {
            cartItems.add(new CartItem(name, imagePath));
            JOptionPane.showMessageDialog(card, name + " added to cart!");
        });
        card.add(addToCart, BorderLayout.SOUTH);

        // Open Product Page when clicked
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Just open UI — no DB connection
                String price = "₹2999";
                String description = "Beautiful saree named " + name + ".\nFabric: Silk\nCare: Dry Clean Only.";
                new productPage(name, price, imagePath, description);
            }
        });

        return card;
    }

    // ---------------- Cart Item Class ----------------
    public static class CartItem {
        String name, imagePath;
        public CartItem(String name, String imagePath) {
            this.name = name;
            this.imagePath = imagePath;
        }
    }

    // ---------------- Run Home Page ----------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new homePage("Alona Shabin"));
    }
}
