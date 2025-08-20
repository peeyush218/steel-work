package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import net.proteanit.sql.DbUtils;

public class RemoveInventory extends JFrame implements ActionListener {

    Choice choiceProduct;
    JTextField tfReduceQty;
    JLabel lblCurrentQty;
    JButton reduce, delete, back;
    JTable table;

    RemoveInventory() {
        getContentPane().setBackground(new Color(255, 204, 204));
        setLayout(null);

        JLabel lblProduct = new JLabel("Select Product");
        lblProduct.setBounds(40, 30, 100, 30);
        add(lblProduct);

        choiceProduct = new Choice();
        choiceProduct.setBounds(160, 30, 180, 30);
        add(choiceProduct);

        JLabel lblQty = new JLabel("Reduce Quantity");
        lblQty.setBounds(40, 80, 120, 30);
        add(lblQty);

        tfReduceQty = new JTextField();
        tfReduceQty.setBounds(160, 80, 180, 30);
        add(tfReduceQty);

        lblCurrentQty = new JLabel("Current Quantity: ");
        lblCurrentQty.setBounds(40, 130, 300, 30);
        add(lblCurrentQty);

        reduce = new JButton("Reduce");
        reduce.setBounds(40, 180, 100, 30);
        reduce.setBackground(Color.BLACK);
        reduce.setForeground(Color.WHITE);
        reduce.addActionListener(this);
        add(reduce);

        delete = new JButton("Delete");
        delete.setBounds(175, 180, 75, 30);
        delete.setBackground(Color.RED);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(285, 180, 75, 30);
        back.setBackground(Color.GRAY);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        table = new JTable();
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(370, 30, 400, 200);
        add(sp);

        loadProductChoices();
        updateCurrentQuantity();

        choiceProduct.addItemListener(e -> updateCurrentQuantity());

        setSize(800, 300);
        setLocation(350, 200);
        setVisible(true);
    }

    private void loadProductChoices() {
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("SELECT product_name FROM inventory");
            choiceProduct.removeAll();
            while (rs.next()) {
                choiceProduct.add(rs.getString("product_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateCurrentQuantity() {
        try {
            conn c = new conn();
            String selected = choiceProduct.getSelectedItem();
            ResultSet rs = c.statement.executeQuery("SELECT quantity FROM inventory WHERE product_name = '" + selected + "'");
            if (rs.next()) {
                int qty = rs.getInt("quantity");
                lblCurrentQty.setText("Current Quantity: " + qty);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {
        String product = choiceProduct.getSelectedItem();
        conn c = new conn();

        if (e.getSource() == reduce) {
            try {
                int reduceQty = Integer.parseInt(tfReduceQty.getText());
                ResultSet rs = c.statement.executeQuery("SELECT quantity FROM inventory WHERE product_name = '" + product + "'");
                if (rs.next()) {
                    int currentQty = rs.getInt("quantity");
                    if (reduceQty > currentQty) {
                        JOptionPane.showMessageDialog(null, "Cannot reduce more than current quantity.");
                    } else {
                        int updatedQty = currentQty - reduceQty;
                        c.statement.executeUpdate("UPDATE inventory SET quantity = " + updatedQty + " WHERE product_name = '" + product + "'");
                        JOptionPane.showMessageDialog(null, "Quantity reduced successfully.");
                        updateCurrentQuantity();

                        // Show updated row
                        ResultSet rs2 = c.statement.executeQuery("SELECT * FROM inventory WHERE product_name = '" + product + "'");
                        table.setModel(DbUtils.resultSetToTableModel(rs2));
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Enter a valid quantity.");
            }
        } else if (e.getSource() == delete) {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this product?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    c.statement.executeUpdate("DELETE FROM inventory WHERE product_name = '" + product + "'");
                    JOptionPane.showMessageDialog(null, "Product deleted successfully.");
                    loadProductChoices();
                    updateCurrentQuantity();
                    table.setModel(DbUtils.resultSetToTableModel(c.statement.executeQuery("SELECT * FROM inventory")));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        } else {
            setVisible(false);
            new Main_class();
        }
    }

    public static void main(String[] args) {
        new RemoveInventory();
    }
}
