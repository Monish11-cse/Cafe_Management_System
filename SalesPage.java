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
import java.sql.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;

public class SalesPage extends JFrame {
    private Map<String, Integer> salesData;
    private JTable salesTable;
    private DefaultTableModel tableModel;

    public SalesPage() {
        setTitle("Sales Page");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        salesData = new LinkedHashMap<>();
        loadGraphData();

        // ----------------- Chart Panel ------------------
        ChartPanel chartPanel = new ChartPanel();
        chartPanel.setPreferredSize(new Dimension(780, 300));
        add(chartPanel, BorderLayout.NORTH);

        // ----------------- Sales Table ------------------
        String[] columns = {"ID", "Sale Date", "Item Name", "Quantity", "Total Price"};
        tableModel = new DefaultTableModel(columns, 0);
        salesTable = new JTable(tableModel);
        loadSalesTableData();

        JScrollPane scrollPane = new JScrollPane(salesTable);
        scrollPane.setPreferredSize(new Dimension(780, 200));
        add(scrollPane, BorderLayout.CENTER);

        // ----------------- Back Button ------------------
        JButton backButton = new JButton("Back to Dashboard");
        backButton.setBackground(new Color(0, 123, 255));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> {
            dispose();
            new DashboardPage(); // Update this class name if needed
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadGraphData() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT item_name, SUM(quantity) as total_quantity FROM sales GROUP BY item_name";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String item = rs.getString("item_name");
                int quantity = rs.getInt("total_quantity");
                salesData.put(item, quantity);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading graph data: " + e.getMessage());
        }
    }

    private void loadSalesTableData() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM sales ORDER BY sale_date DESC";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                Timestamp date = rs.getTimestamp("sale_date");
                String item = rs.getString("item_name");
                int qty = rs.getInt("quantity");
                double total = rs.getDouble("total_price");

                tableModel.addRow(new Object[]{id, date.toString(), item, qty, total});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading table data: " + e.getMessage());
        }
    }

    // --------- Inner Panel for Chart Drawing ----------
    class ChartPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (salesData.isEmpty()) {
                g.drawString("No data to display", getWidth() / 2 - 50, getHeight() / 2);
                return;
            }

            Graphics2D g2 = (Graphics2D) g;
            int width = getWidth(), height = getHeight();
            int padding = 40;
            int barWidth = (width - 2 * padding) / salesData.size() - 10;
            int maxBarHeight = height - 2 * padding;
            int maxVal = Collections.max(salesData.values());

            int x = padding;
            int baseY = height - padding;

            g2.setColor(Color.BLUE);
            int i = 0;

            for (Map.Entry<String, Integer> entry : salesData.entrySet()) {
                String item = entry.getKey();
                int qty = entry.getValue();

                int barHeight = (int) ((double) qty / maxVal * maxBarHeight);
                int barX = x + i * (barWidth + 10);
                int barY = baseY - barHeight;

                g2.fillRect(barX, barY, barWidth, barHeight);
                g2.setColor(Color.BLACK);
                g2.drawString(item, barX, baseY + 15);
                g2.drawString(String.valueOf(qty), barX, barY - 5);
                g2.setColor(Color.BLUE);
                i++;
            }

            g2.setColor(Color.BLACK);
            g2.drawLine(padding, baseY, width - padding, baseY); // X-axis
            g2.drawLine(padding, baseY, padding, padding);       // Y-axis
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SalesPage::new);
    }
}
