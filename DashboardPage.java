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

//package com.mycompany.cafemanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardPage extends JFrame {
    public DashboardPage() {
        setTitle("Cafe Management Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 248, 220));
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(60, 300, 60, 300));

        JLabel titleLabel = new JLabel("Cafe Management Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 48));
        titleLabel.setForeground(new Color(255, 94, 19));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);

        mainPanel.add(createNavButton("Go to Order Page", e -> switchPage(new OrderPage())));
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(createNavButton("Go to Sales Page", e -> switchPage(new SalesPage())));
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(createNavButton("Go to Customer Page", e -> switchPage(new CustomerPage())));
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(createNavButton("Add New Product", e -> switchPage(new AddProductPage())));
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(createNavButton("Remove Menu Item", e -> {
            // Launch the standalone remove page
            new RemoveProductPage();
        }));

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JButton createNavButton(String text, ActionListener listener) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 22));
        btn.setMaximumSize(new Dimension(400, 60));
        btn.setBackground(new Color(255, 94, 19));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(listener);
        return btn;
    }

    private void switchPage(JFrame next) {
        dispose();
        next.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardPage::new);
    }
}

