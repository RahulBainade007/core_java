 import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SmartInventoryAutoOrder extends JFrame {
    private JTextField nameField, quantityField, priceField, thresholdField;
    private JTable itemTable;
    private DefaultTableModel tableModel;
    private Connection conn;

    public SmartInventoryAutoOrder() {
        setTitle("Smart Inventory with Auto-Ordering");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Item"));

        nameField = new JTextField();
        quantityField = new JTextField();
        priceField = new JTextField();
        thresholdField = new JTextField();
        JButton addButton = new JButton("Add Item");

        inputPanel.add(new JLabel("Item Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("Quantity:")); inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Price:")); inputPanel.add(priceField);
        inputPanel.add(new JLabel("Threshold:")); inputPanel.add(thresholdField);
        inputPanel.add(new JLabel()); inputPanel.add(addButton);

        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Quantity", "Price", "Threshold"}, 0);
        itemTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(itemTable);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        connectToDB();
        loadItems();

        addButton.addActionListener(e -> addItem());

        setVisible(true);
    }

    private void connectToDB() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:inventory.db");
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS items (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, quantity INTEGER, price REAL, threshold INTEGER)");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS orders (id INTEGER PRIMARY KEY AUTOINCREMENT, item_id INTEGER, order_quantity INTEGER, order_date TEXT)");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + e.getMessage());
        }
    }

    private void loadItems() {
        try {
            tableModel.setRowCount(0);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM items");
            while (rs.next()) {
                tableModel.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getInt("quantity"), rs.getDouble("price"), rs.getInt("threshold")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addItem() {
        try {
            String name = nameField.getText();
            int quantity = Integer.parseInt(quantityField.getText());
            double price = Double.parseDouble(priceField.getText());
            int threshold = Integer.parseInt(thresholdField.getText());

            PreparedStatement ps = conn.prepareStatement("INSERT INTO items(name, quantity, price, threshold) VALUES(?, ?, ?, ?)");
            ps.setString(1, name);
            ps.setInt(2, quantity);
            ps.setDouble(3, price);
            ps.setInt(4, threshold);
            ps.executeUpdate();

            checkAndGenerateOrder(name);

            loadItems();
            clearFields();
            JOptionPane.showMessageDialog(this, "Item added successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void checkAndGenerateOrder(String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM items WHERE name = ?");
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            int id = rs.getInt("id");
            int quantity = rs.getInt("quantity");
            int threshold = rs.getInt("threshold");
            if (quantity < threshold) {
                int orderQty = threshold - quantity + 10; // Order extra buffer
                PreparedStatement orderStmt = conn.prepareStatement("INSERT INTO orders(item_id, order_quantity, order_date) VALUES(?, ?, datetime('now'))");
                orderStmt.setInt(1, id);
                orderStmt.setInt(2, orderQty);
                orderStmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Auto-order generated for " + name + " (Qty: " + orderQty + ")");
            }
        }
    }

    private void clearFields() {
        nameField.setText("");
        quantityField.setText("");
        priceField.setText("");
        thresholdField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SmartInventoryAutoOrder::new);
    }
}
