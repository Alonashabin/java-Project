package projcet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class admin extends JFrame {

    private JPanel productPanel;
    private List<Product> products = new ArrayList<>();
    private DefaultTableModel paymentModel, profileModel;

    public admin() {
        setTitle("SareeStore - Admin Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // ------------------- Tabs -------------------
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));

        // --- PRODUCTS TAB ---
        productPanel = new JPanel();
        productPanel.setBackground(Color.WHITE);
        productPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 30));
        JScrollPane productScroll = new JScrollPane(productPanel);
        productScroll.getVerticalScrollBar().setUnitIncrement(16);
        productScroll.setBorder(null);

        JPanel productTab = new JPanel(new BorderLayout());
        productTab.setBackground(Color.WHITE);
        productTab.setBorder(new EmptyBorder(20, 20, 20, 20));
        productTab.add(productScroll, BorderLayout.CENTER);

        JButton addProductBtn = new JButton("➕ Add Product");
        styleButton(addProductBtn);
        addProductBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Add Product functionality will connect to DB later"));

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(addProductBtn);
        productTab.add(btnPanel, BorderLayout.SOUTH);

        tabbedPane.addTab("Products", productTab);

        // --- PAYMENTS TAB ---
        String[] paymentColumns = {"Customer Name", "Email", "Product", "Amount (₹)", "Status"};
        paymentModel = new DefaultTableModel(paymentColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable paymentTable = new JTable(paymentModel);
        styleTable(paymentTable);
        JScrollPane paymentScroll = new JScrollPane(paymentTable);
        JPanel paymentTabPanel = new JPanel(new BorderLayout());
        paymentTabPanel.add(paymentScroll, BorderLayout.CENTER);
        paymentTabPanel.setBackground(Color.WHITE);
        tabbedPane.addTab("Payments", paymentTabPanel);

        // --- CUSTOMERS TAB ---
        String[] profileColumns = {"Customer Name", "Email", "Phone", "Total Orders", "Total Spent (₹)"};
        profileModel = new DefaultTableModel(profileColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable profileTable = new JTable(profileModel);
        styleTable(profileTable);
        JScrollPane profileScroll = new JScrollPane(profileTable);
        profileScroll.setBorder(null);
        JPanel profileTabPanel = new JPanel(new BorderLayout());
        profileTabPanel.add(profileScroll, BorderLayout.CENTER);
        profileTabPanel.setBackground(Color.WHITE);
        tabbedPane.addTab("Customers", profileTabPanel);

        add(tabbedPane, BorderLayout.CENTER);

        // ------------------- Top Navigation -------------------
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel("🌸 SareeStore Admin 🌸");
        logo.setFont(new Font("Serif", Font.BOLD, 28));
        logo.setForeground(new Color(255, 105, 180));
        topBar.add(logo, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        styleButton(logoutBtn);
        logoutBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Logout functionality will connect to DB later"));
        topBar.add(logoutBtn, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // ------------------- Placeholder Products -------------------
        addProductPlaceholder("Elegant Silk Saree", "images/silk1.jpg", "Blue", "Pure silk, embroidery work", 2999);
        addProductPlaceholder("Designer Cotton Saree", "images/cotton1.jpg", "Red", "100% cotton, floral print", 1999);
        addProductPlaceholder("Banarasi Saree", "images/banarasi1.jpg", "Gold", "Banarasi silk, traditional design", 3599);

        setVisible(true);
    }

    // ------------------- Helper Methods -------------------
    private void styleButton(JButton btn) {
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
    }

    private void addProductPlaceholder(String name, String imagePath, String color, String details, int price) {
        Product product = new Product(name, price, color, details, imagePath);
        products.add(product);

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(220, 400));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 2));

        // Image
        ImageIcon icon = new ImageIcon(new ImageIcon(product.getImagePath())
                .getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH));
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(imageLabel, BorderLayout.NORTH);

        // Name
        JLabel nameLabel = new JLabel(product.getName(), SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setForeground(new Color(65, 105, 225));
        card.add(nameLabel, BorderLayout.CENTER);

        // Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);

        JLabel priceLabel = new JLabel("₹" + product.getPrice());
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        priceLabel.setForeground(new Color(255, 105, 180));
        JLabel colorLabel = new JLabel("Color: " + product.getColor());
        JLabel detailsLabel = new JLabel("<html><body style='width:180px'>" + product.getDetails() + "</body></html>");

        infoPanel.add(priceLabel);
        infoPanel.add(colorLabel);
        infoPanel.add(detailsLabel);
        infoPanel.add(Box.createVerticalStrut(5));

        // Delete Button
        JButton deleteBtn = new JButton("Delete");
        styleButton(deleteBtn);
        deleteBtn.setBackground(new Color(255, 105, 180));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(card,
                    "Are you sure you want to delete " + product.getName() + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                products.remove(product);
                productPanel.remove(card);
                productPanel.revalidate();
                productPanel.repaint();
            }
        });
        infoPanel.add(deleteBtn);

        card.add(infoPanel, BorderLayout.SOUTH);

        // Click to view product details
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(card,
                        product.getName() + "\nPrice: ₹" + product.getPrice() +
                                "\nColor: " + product.getColor() +
                                "\nDetails: " + product.getDetails(),
                        "Product Details",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        productPanel.add(card);
        productPanel.revalidate();
        productPanel.repaint();
    }

    // ------------------- Product Class -------------------
    static class Product {
        private String name, color, details, imagePath;
        private int price;

        public Product(String name, int price, String color, String details, String imagePath) {
            this.name = name;
            this.price = price;
            this.color = color;
            this.details = details;
            this.imagePath = imagePath;
        }

        public String getName() { return name; }
        public int getPrice() { return price; }
        public String getColor() { return color; }
        public String getDetails() { return details; }
        public String getImagePath() { return imagePath; }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(admin::new);
    }
}
