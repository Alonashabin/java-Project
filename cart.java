package projcet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

@SuppressWarnings("serial")
public class cart extends JFrame {

    public cart(List<homePage.CartItem> cartItems) {
        setTitle(" Cart Page - SareeStore");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // Top Label
        JLabel title = new JLabel("🛒 Your Cart");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(140, 40, 80));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(title, BorderLayout.NORTH);

        // Table
        String[] columns = {"Saree", "Image", "Quantity", "Price (₹)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2; // Only quantity editable
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 1) return ImageIcon.class;
                return Object.class;
            }
        };

        int defaultPrice = 1999; // placeholder price
        for (homePage.CartItem item : cartItems) {
            ImageIcon icon = new ImageIcon(new ImageIcon(item.imagePath)
                    .getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
            model.addRow(new Object[]{item.name, icon, 1, defaultPrice});
        }

        JTable table = new JTable(model);
        table.setRowHeight(110);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Total & Checkout Panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        bottomPanel.setBackground(Color.WHITE);

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.setBackground(new Color(255, 105, 180));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFont(new Font("Arial", Font.BOLD, 16));
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        checkoutBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Proceeding to payment...");
        });

        bottomPanel.add(checkoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
