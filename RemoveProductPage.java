/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MURUGAN N
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class RemoveProductPage extends JFrame {
    private static final String[] DEFAULT_PRODUCTS = {
        "Pizza,99.0", "Burger,59.0", "Coffee,29.0", "Pasta,79.0", "Cake,39.0"
    };

    private JComboBox<String> productCombo;
    private JButton removeButton, cancelButton;
    private List<String> allProducts;

    public RemoveProductPage() {
        setTitle("Remove Menu Item");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 248, 220));
        setLayout(new BorderLayout());

        // Load product list - defaults + file contents
        allProducts = loadProducts();

        // Combo box panel
        JPanel comboPanel = new JPanel();
        comboPanel.setBackground(new Color(255, 248, 220));
        comboPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        productCombo = new JComboBox<>(allProducts.toArray(new String[0]));
        productCombo.setFont(new Font("Arial", Font.PLAIN, 18));
        comboPanel.add(new JLabel("Select product to remove:"));
        comboPanel.add(productCombo);
        add(comboPanel, BorderLayout.CENTER);

        // Button panel
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(255, 248, 220));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        removeButton = new JButton("Remove");
        removeButton.setFont(new Font("Arial", Font.BOLD, 16));
        removeButton.setBackground(new Color(255, 94, 19));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(e -> onRemove());

        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 16));
        cancelButton.setBackground(new Color(128, 128, 128));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(e -> dispose());

        btnPanel.add(removeButton);
        btnPanel.add(cancelButton);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private List<String> loadProducts() {
        List<String> products = new ArrayList<>(Arrays.asList(DEFAULT_PRODUCTS));
        File file = new File("products.txt");
        
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty() && !products.contains(line)) {
                        products.add(line);
                    }
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Unable to load products.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return products;
    }

    private void onRemove() {
        String selected = (String) productCombo.getSelectedItem();
        if (selected == null || selected.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No product selected.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Check if it's a default product
        if (Arrays.asList(DEFAULT_PRODUCTS).contains(selected)) {
            JOptionPane.showMessageDialog(this,
                    "Cannot remove default products.\nDefault product: " + selected.split(",")[0],
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        File inputFile = new File("products.txt");
        if (!inputFile.exists()) {
            JOptionPane.showMessageDialog(this, "No products file found.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        File tempFile = new File("products_temp.txt");
        boolean removed = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {
            
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().equals(selected)) {
                    bw.write(line);
                    bw.newLine();
                } else {
                    removed = true;
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error removing product.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Only proceed if we actually found and removed the product
        if (removed) {
            // Replace original file
            if (!inputFile.delete()) {
                JOptionPane.showMessageDialog(this, "Error updating products file.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!tempFile.renameTo(inputFile)) {
                JOptionPane.showMessageDialog(this, "Error updating products file.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Update the combo box
            allProducts.remove(selected);
            productCombo.removeItem(selected);
            
            JOptionPane.showMessageDialog(this,
                    "Product removed successfully: " + selected.split(",")[0],
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Product not found in file: " + selected.split(",")[0],
                    "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RemoveProductPage::new);
    }
}
