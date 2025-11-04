/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MURUGAN N
 */
//package com.mycompany.cafemanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AddProductPage extends JFrame implements ActionListener {
    private JTextField nameField, priceField;
    private JButton addButton, backButton;

    public AddProductPage() {
        setTitle("Add Product");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));

        JLabel nameLabel = new JLabel("Product Name:");
        nameField = new JTextField();

        JLabel priceLabel = new JLabel("Product Price:");
        priceField = new JTextField();

        addButton = new JButton("Add Product");
        addButton.addActionListener(this);
        addButton.setBackground(new Color(0, 153, 76));
        addButton.setForeground(Color.WHITE);

        backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> {
            dispose();
            new DashboardPage();
        });

        add(nameLabel);
        add(nameField);
        add(priceLabel);
        add(priceField);
        add(addButton);
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();
        String priceText = priceField.getText().trim();

        if (name.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        try {
            double price = Double.parseDouble(priceText);

            try (Connection conn = DBConnection.getConnection()) {
                String query = "INSERT INTO products (name, price) VALUES (?, ?)";
                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, name);
                ps.setDouble(2, price);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Product added successfully.");
                nameField.setText("");
                priceField.setText("");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid price.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AddProductPage::new);
    }
}