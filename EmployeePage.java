/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author murugan
 */
import javax.swing.*;
import java.awt.FlowLayout;  // Import for FlowLayout

public class EmployeePage extends JFrame {

    public EmployeePage() {
        setTitle("Employee Management");
        setLayout(new FlowLayout());

        // Labels and Text Fields for Employee Information
        JLabel nameLabel = new JLabel("Employee Name:");
        JTextField nameField = new JTextField(20);
        add(nameLabel);
        add(nameField);

        JLabel roleLabel = new JLabel("Role:");
        JTextField roleField = new JTextField(20);
        add(roleLabel);
        add(roleField);

        // Button to save employee details
        JButton saveButton = new JButton("Save Employee");
        saveButton.addActionListener(e -> {
            String name = nameField.getText();
            String role = roleField.getText();
            // Save to file or database
            JOptionPane.showMessageDialog(this, "Employee Saved: " + name + " - " + role);
        });
        add(saveButton);

        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new EmployeePage();
    }
}