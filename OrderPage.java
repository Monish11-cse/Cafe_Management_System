/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author murugan
 */

//package com.mycompany.cafemanagement;

//package com.mycompany.cafemanagement;

//package com.mycompany.cafemanagement;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class OrderPage extends JFrame implements ActionListener {
    private JPanel foodPanel, cartPanel;
    private JButton addToCartButton, checkoutButton;
    private JTextField quantityField;
    private JComboBox<String> foodComboBox;
    private JLabel totalLabel;
    private JTextArea cartItemsArea;

    private List<String> orderList = new ArrayList<>();
    private List<Integer> quantityList = new ArrayList<>();
    private double total = 0.0;

    private Map<String, Double> productPriceMap = new HashMap<>();
    private String[] foodItems;

    public OrderPage() {
        setTitle("Order Management");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        loadProducts();

        JLabel titleLabel = new JLabel("Place Your Order", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 50));
        titleLabel.setForeground(new Color(255, 153, 51));
        titleLabel.setBounds(500, 50, 600, 60);
        add(titleLabel);

        foodPanel = new JPanel(new GridLayout(6,1,10,10));
        foodPanel.setBounds(150, 150, 450, 350);
        foodPanel.setBackground(new Color(245,245,245));
        foodComboBox = new JComboBox<>(foodItems);
        foodComboBox.setFont(new Font("Arial", Font.PLAIN, 20));
        foodPanel.add(foodComboBox);
        JLabel qtyLabel = new JLabel("Enter Quantity:");
        qtyLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        foodPanel.add(qtyLabel);
        quantityField = new JTextField("1");
        quantityField.setFont(new Font("Arial", Font.PLAIN, 20));
        foodPanel.add(quantityField);
        addToCartButton = new JButton("Add to Cart");
        addToCartButton.setFont(new Font("Arial", Font.BOLD, 20));
        addToCartButton.setBackground(new Color(255,153,51));
        addToCartButton.setForeground(Color.WHITE);
        addToCartButton.addActionListener(this);
        foodPanel.add(addToCartButton);
        add(foodPanel);

        cartPanel = new JPanel(new GridLayout(7,1,10,10));
        cartPanel.setBounds(700, 150, 450, 350);
        cartPanel.setBackground(new Color(245,245,245));
        JLabel cartTitle = new JLabel("Your Cart", SwingConstants.CENTER);
        cartTitle.setFont(new Font("Arial", Font.BOLD, 30));
        cartTitle.setForeground(new Color(255,153,51));
        cartPanel.add(cartTitle);

        cartItemsArea = new JTextArea("No items in cart");
        cartItemsArea.setFont(new Font("Arial", Font.PLAIN, 18));
        cartItemsArea.setEditable(false);
        cartPanel.add(new JScrollPane(cartItemsArea));

        totalLabel = new JLabel("Total: ₹0.00", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 25));
        totalLabel.setForeground(new Color(0,153,51));
        cartPanel.add(totalLabel);

        checkoutButton = new JButton("Checkout");
        checkoutButton.setFont(new Font("Arial", Font.BOLD, 20));
        checkoutButton.setBackground(new Color(255,94,19));
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.addActionListener(this);
        cartPanel.add(checkoutButton);
        add(cartPanel);

        setVisible(true);
    }

    private void loadProducts() {
        List<String> products = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name, price FROM products")) {

            while (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                products.add(name + "," + price);
                productPriceMap.put(name, price);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading products from database.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        foodItems = products.toArray(new String[0]);
    }

    private void updateCartDisplay() {
        StringBuilder cartContent = new StringBuilder();
        if (orderList.isEmpty()) {
            cartContent.append("No items in cart");
        } else {
            for (int i = 0; i < orderList.size(); i++) {
                String item = orderList.get(i);
                int qty = quantityList.get(i);
                double price = productPriceMap.getOrDefault(item, 0.0);
                cartContent.append(String.format("%s x%d = ₹%.2f\n", item, qty, price * qty));
            }
        }
        cartItemsArea.setText(cartContent.toString());
    }

    private void saveSaleToDatabase() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO sales (sale_date, item_name, quantity, total_price) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            for (int i = 0; i < orderList.size(); i++) {
                String item = orderList.get(i);
                int qty = quantityList.get(i);
                double price = productPriceMap.getOrDefault(item, 0.0);

                ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                ps.setString(2, item);
                ps.setInt(3, qty);
                ps.setDouble(4, price * qty);
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error saving sale to database.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("========= RECEIPT =========\n");
        receipt.append("Date: ").append(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date())).append("\n\n");
        receipt.append("ITEMS:\n");

        for (int i = 0; i < orderList.size(); i++) {
            String item = orderList.get(i);
            int qty = quantityList.get(i);
            double price = productPriceMap.getOrDefault(item, 0.0);
            receipt.append(String.format("- %-15s x%2d  ₹%7.2f\n", item, qty, price * qty));
        }

        receipt.append("\nTOTAL: ₹").append(String.format("%.2f", total)).append("\n");
        receipt.append("===========================");

        JTextArea receiptArea = new JTextArea(receipt.toString());
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        receiptArea.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(receiptArea), "Order Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addToCartButton) {
            String itemLine = (String) foodComboBox.getSelectedItem();
            if (itemLine == null) return;
            String item = itemLine.split(",")[0];

            int qty;
            try {
                qty = Integer.parseInt(quantityField.getText().trim());
                if (qty <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid positive quantity.");
                return;
            }

            orderList.add(item);
            quantityList.add(qty);
            total += productPriceMap.getOrDefault(item, 0.0) * qty;
            totalLabel.setText("Total: ₹" + String.format("%.2f", total));
            updateCartDisplay();
        }

        if (e.getSource() == checkoutButton) {
            if (orderList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Your cart is empty!");
                return;
            }

            saveSaleToDatabase();
            showReceipt();

            orderList.clear();
            quantityList.clear();
            total = 0.0;
            updateCartDisplay();
            totalLabel.setText("Total: ₹0.00");

            dispose();
            new DashboardPage();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(OrderPage::new);
    }
}
