package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame {
    Main_class(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,1120,630);
        add(img);

        JLabel heading = new JLabel("Steel Work Management System");
        heading.setBounds(340,155,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        img.add(heading);

        JButton add = new JButton("Add Worker");
        add.setBounds(335,270,150,40);
        add.setForeground(Color.WHITE);
        add.setBackground(Color.black);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
                setVisible(false);
            }
        });
        img.add(add);

        JButton view = new JButton("View Worker");
        view.setBounds(565,270,150,40);
        view.setForeground(Color.WHITE);
        view.setBackground(Color.black);
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Employee();
                setVisible(false);
            }
        });
        img.add(view);

        JButton rem = new JButton("Remove Worker");
            rem.setBounds(335,320,150,40);
        rem.setForeground(Color.WHITE);
        rem.setBackground(Color.black);
        rem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RemoveEmployee();
            }
        });
        img.add(rem);

        JButton inventory = new JButton("Add Inventory");
        inventory.setBounds(565, 320, 150, 40); // Adjust Y position to appear below "Remove Worker"
        inventory.setForeground(Color.WHITE);
        inventory.setBackground(Color.BLACK);
        inventory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddInventory(); // Opens the Inventory window
            }
        });
        img.add(inventory); // Add to the same panel as other buttons

        JButton viewInventory = new JButton("View Inventory");
        viewInventory.setBounds(335, 370, 150, 40);
        viewInventory.setForeground(Color.WHITE);
        viewInventory.setBackground(Color.BLACK);
        viewInventory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewInventory(); // <-- Make sure ViewInventory.java exists
            }
        });
        img.add(viewInventory);

        JButton removeInventory = new JButton("Remove Inventory");
        removeInventory.setBounds(565, 370, 150, 40);
        removeInventory.setForeground(Color.WHITE);
        removeInventory.setBackground(Color.BLACK);
        removeInventory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RemoveInventory(); // <-- Make sure ViewInventory.java exists
            }
        });
        img.add(removeInventory);

        setSize(1120,630);
        setLocation(250,100);
        setLayout(null);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Main_class();
    }
}