package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddInventory extends JFrame implements ActionListener {

    JTextField tfProductName, tfQuantity;
    JButton addBtn, backBtn;

    AddInventory() {
        setLayout(null);
        getContentPane().setBackground(new Color(255, 235, 170));

        JLabel lblProduct = new JLabel("Product Name");
        lblProduct.setBounds(40, 50, 100, 30);
        add(lblProduct);

        tfProductName = new JTextField();
        tfProductName.setBounds(160, 50, 200, 30);
        add(tfProductName);

        JLabel lblQty = new JLabel("Quantity");
        lblQty.setBounds(40, 100, 100, 30);
        add(lblQty);

        tfQuantity = new JTextField();
        tfQuantity.setBounds(160, 100, 200, 30);
        add(tfQuantity);

        addBtn = new JButton("Add");
        addBtn.setBounds(60, 160, 120, 30);
        addBtn.setBackground(Color.BLACK);
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(this);
        add(addBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(220, 160, 120, 30);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setSize(450, 300);
        setLocation(450, 250);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            String product = tfProductName.getText().trim();
            String qtyText = tfQuantity.getText().trim();

            if (product.equals("") || qtyText.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter both fields.");
                return;
            }

            try {
                int quantity = Integer.parseInt(qtyText);
                conn c = new conn();

                // Check if product already exists
                ResultSet rs = c.statement.executeQuery("SELECT * FROM inventory WHERE product_name = '" + product + "'");
                if (rs.next()) {
                    int existingQty = rs.getInt("quantity");
                    int newQty = existingQty + quantity;

                    // Update quantity
                    c.statement.executeUpdate("UPDATE inventory SET quantity = " + newQty + " WHERE product_name = '" + product + "'");
                    JOptionPane.showMessageDialog(null, "Existing product updated.");
                } else {
                    // Add new product
                    c.statement.executeUpdate("INSERT INTO inventory (product_name, quantity) VALUES ('" + product + "', " + quantity + ")");
                    JOptionPane.showMessageDialog(null, "New product added.");
                }

                tfProductName.setText("");
                tfQuantity.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid quantity.");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else {
            setVisible(false);
            new Main_class();
        }
    }

    public static void main(String[] args) {
        new AddInventory();
    }
}
