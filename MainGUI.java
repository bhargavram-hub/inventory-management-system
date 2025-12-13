
/*
    ===================== MAINGUI.JAVA – CO CONCEPT SUMMARY =====================

    ✔ CO1 – Basic Programming Constructs
        - Variables, loops, user inputs, conditional checks

    ✔ CO2 – Algorithmic Thinking
        - Interaction with Inventory search algorithm
        - Data preparation for JTable

    ✔ CO3 – Problem-Solving Approaches
        - Event-driven processing (GUI actions)
        - Handling multiple GUI workflows

    ✔ CO4 – OOP & Modular Design
        - Uses separate classes: Product, Inventory, GUI
        - Encapsulation of GUI methods (showAdd, showRemove, etc.)
        - Anonymous inner classes for event handling

    ✔ CO5 – Use of APIs & Abstraction
        - Uses Swing components: JFrame, JPanel, JTable, JOptionPane
        - Custom Border class (RoundedBorder)
        - Layout managers (BorderLayout, GridLayout)

    ✔ CO6 – Robust Application Skills
        - Exception handling for user input errors
        - Input validation
        - Graceful error messages with dialogs

    ===============================================================================
*/

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MainGUI {

    // CO4: Object references to GUI frame and Inventory module
    private JFrame frame;
    private Inventory inventory;

    // CO1/CO4: Constructor initializes inventory + GUI setup
    public MainGUI() {
        inventory = new Inventory();
        initialize();
    }

    // CO5: Uses Swing Components & Layout Managers
    private void initialize() {
        frame = new JFrame("Inventory Management System");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // CO5: UI styling & headers
        JLabel header = new JLabel("INVENTORY DASHBOARD", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 28));
        header.setOpaque(true);
        header.setBackground(new Color(30, 144, 255));
        header.setForeground(Color.WHITE);
        header.setBorder(new EmptyBorder(20, 0, 20, 0));
        frame.add(header, BorderLayout.NORTH);

        // CO5: Button Grid Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 3, 20, 20));
        buttonPanel.setBorder(new EmptyBorder(30, 50, 30, 50));
        buttonPanel.setBackground(new Color(245, 245, 245));

        // CO4: Modular GUI button creation
        JButton addBtn = createButton("Add Product");
        JButton removeBtn = createButton("Remove Product");
        JButton searchBtn = createButton("Search Product");
        JButton displayBtn = createButton("Display Products");
        JButton updateBtn = createButton("Update Quantity");
        JButton exitBtn = createButton("Exit");

        buttonPanel.add(addBtn); 
        buttonPanel.add(removeBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(displayBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(exitBtn);

        frame.add(buttonPanel, BorderLayout.CENTER);

        // CO3/CO4: Event-driven programming (anonymous listeners)
        addBtn.addActionListener(e -> showAddProduct());
        removeBtn.addActionListener(e -> showRemoveProduct());
        searchBtn.addActionListener(e -> showSearchProduct());
        displayBtn.addActionListener(e -> showDisplayProducts());
        updateBtn.addActionListener(e -> showUpdateQuantity());
        exitBtn.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }

    // CO4: Encapsulation – helper for button creation
    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(new Color(30, 144, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new RoundedBorder(15));
        return btn;
    }

    // CO5: Custom Border class (Abstraction)
    private static class RoundedBorder implements Border {
        private int radius;
        public RoundedBorder(int radius) { this.radius = radius; }

        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius+1, this.radius+1, this.radius+2, this.radius);
        }
        public boolean isBorderOpaque() { return false; }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.setColor(Color.BLACK);
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

    // CO3/CO6: Handles user input + errors while adding product
    private void showAddProduct() {
        JFrame addFrame = new JFrame("Add Product");
        addFrame.setSize(400, 400);
        addFrame.setLocationRelativeTo(frame);
        addFrame.setLayout(new GridLayout(5, 2, 10, 10));
        addFrame.setResizable(false);

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField qtyField = new JTextField();
        JTextField priceField = new JTextField();

        addFrame.add(new JLabel("Product ID:"));   addFrame.add(idField);
        addFrame.add(new JLabel("Name:"));         addFrame.add(nameField);
        addFrame.add(new JLabel("Quantity:"));     addFrame.add(qtyField);
        addFrame.add(new JLabel("Price:"));        addFrame.add(priceField);

        JButton submitBtn = new JButton("Add Product");
        submitBtn.setBackground(new Color(34, 139, 34));
        submitBtn.setForeground(Color.WHITE);

        addFrame.add(new JLabel());
        addFrame.add(submitBtn);

        submitBtn.addActionListener(e -> {
            try {
                // CO1: Reading input
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                int qty = Integer.parseInt(qtyField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());

                inventory.addProduct(new Product(id, name, qty, price)); // CO4: Object interaction
                JOptionPane.showMessageDialog(addFrame, "Product Added!");
                addFrame.dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addFrame, "Error: " + ex.getMessage());
            }
        });

        addFrame.setVisible(true);
    }

    // CO3/CO6: Error handling for removal
    private void showRemoveProduct() {
        String id = JOptionPane.showInputDialog(frame, "Enter Product ID to remove:");
        if (id != null) {
            try {
                inventory.removeProduct(id.trim());
                JOptionPane.showMessageDialog(frame, "Product removed!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
            }
        }
    }

    // CO2/CO6: Uses search algorithm + validation
    private void showSearchProduct() {
        String id = JOptionPane.showInputDialog(frame, "Enter Product ID to search:");
        if (id != null) {
            try {
                Product p = inventory.searchProduct(id.trim());
                JOptionPane.showMessageDialog(frame, "FOUND:\n" + p);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
            }
        }
    }

    // CO2/CO5: Table rendering for product list
    private void showDisplayProducts() {
        JFrame dispFrame = new JFrame("All Products");
        dispFrame.setSize(600, 400);
        dispFrame.setLocationRelativeTo(frame);

        List<Product> products = inventory.getProducts();
        String[] cols = {"ID", "Name", "Quantity", "Price"};
        Object[][] data = new Object[products.size()][4];

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            data[i][0] = p.getId();
            data[i][1] = p.getName();
            data[i][2] = p.getQuantity();
            data[i][3] = p.getPrice();
        }

        JTable table = new JTable(data, cols);
        JScrollPane scroll = new JScrollPane(table);
        dispFrame.add(scroll);
        dispFrame.setVisible(true);
    }

    // CO3/CO6: Input validation + callbacks
    private void showUpdateQuantity() {
        JTextField idField = new JTextField();
        JTextField qtyField = new JTextField();

        Object[] message = {
            "Product ID:", idField,
            "New Quantity:", qtyField
        };

        int option = JOptionPane.showConfirmDialog(frame, message, 
            "Update Quantity", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                inventory.updateQuantity(
                    idField.getText().trim(),
                    Integer.parseInt(qtyField.getText().trim())
                );
                JOptionPane.showMessageDialog(frame, "Quantity Updated!");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
            }
        }
    }

    // CO5: Swing thread safety with invokeLater
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainGUI::new);
    }
}

