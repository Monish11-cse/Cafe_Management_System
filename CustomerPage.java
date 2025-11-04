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

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CustomerPage extends JFrame {
    JTextField nameField, emailField, phoneField;
    JButton saveButton, backButton, resetButton, historyButton, clearHistoryButton;

    public CustomerPage() {
        setTitle("Customer Info");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        getContentPane().setBackground(new Color(255, 248, 220)); // Light cream

        // Title Label
        JLabel titleLabel = new JLabel("Customer Information", JLabel.CENTER);
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 50));
        titleLabel.setBounds(400, 50, 600, 60);
        titleLabel.setForeground(new Color(255, 94, 19));
        add(titleLabel);

        // Name Label & Field
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 22));
        nameLabel.setBounds(100, 150, 200, 40);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 22));
        nameField.setBounds(300, 150, 400, 40);
        add(nameField);

        // Email Label & Field
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 22));
        emailLabel.setBounds(100, 220, 200, 40);
        add(emailLabel);
        emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 22));
        emailField.setBounds(300, 220, 400, 40);
        add(emailField);

        // Phone Label & Field
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Arial", Font.PLAIN, 22));
        phoneLabel.setBounds(100, 290, 200, 40);
        add(phoneLabel);
        phoneField = new JTextField();
        phoneField.setFont(new Font("Arial", Font.PLAIN, 22));
        phoneField.setBounds(300, 290, 400, 40);
        add(phoneField);

        // Save Button
        saveButton = new JButton("Save Info");
        saveButton.setFont(new Font("Arial", Font.BOLD, 20));
        saveButton.setBounds(300, 400, 180, 50);
        saveButton.setBackground(new Color(0, 153, 76));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
            String data = "Name: " + name + ", Email: " + email + ", Phone: " + phone + ", Date: " + date + "\n";

            try (FileWriter fw = new FileWriter("customers.txt", true)) {
                fw.write(data);
                JOptionPane.showMessageDialog(this, "Customer information saved!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        add(saveButton);

        // Reset Input Button
        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.BOLD, 20));
        resetButton.setBounds(500, 400, 150, 50);
        resetButton.setBackground(new Color(255, 102, 102));
        resetButton.setForeground(Color.WHITE);
        resetButton.addActionListener(e -> {
            nameField.setText("");
            emailField.setText("");
            phoneField.setText("");
        });
        add(resetButton);

        // View History Button
        historyButton = new JButton("View Customer History");
        historyButton.setFont(new Font("Arial", Font.BOLD, 20));
        historyButton.setBounds(680, 400, 300, 50);
        historyButton.setBackground(new Color(100, 149, 237)); // Cornflower Blue
        historyButton.setForeground(Color.WHITE);
        historyButton.addActionListener(e -> {
            File file = new File("customers.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(this, "No customer history found.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNextLine()) {
                    sb.append(scanner.nextLine()).append("\n");
                }
                JTextArea textArea = new JTextArea(sb.toString());
                textArea.setEditable(false);
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(600, 400));
                JOptionPane.showMessageDialog(this, scrollPane, "Customer History", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error reading history.");
            }
        });
        add(historyButton);

        // Clear History Button (New Feature)
        clearHistoryButton = new JButton("Clear History");
        clearHistoryButton.setFont(new Font("Arial", Font.BOLD, 20));
        clearHistoryButton.setBounds(1000, 400, 250, 50);
        clearHistoryButton.setBackground(new Color(139, 0, 0));
        clearHistoryButton.setForeground(Color.WHITE);
        clearHistoryButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete all customer history?",
                    "Confirm Clear",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    new FileWriter("customers.txt", false).close(); // Clear the file
                    JOptionPane.showMessageDialog(this, "Customer history cleared.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error clearing history.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        add(clearHistoryButton);

        // Back Button
        backButton = new JButton("Back to Dashboard");
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.setBounds(1000, 470, 250, 50);
        backButton.setBackground(new Color(70, 130, 180));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> {
            dispose();
            new DashboardPage(); // Ensure this class exists
        });
        add(backButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CustomerPage();
    }
}
