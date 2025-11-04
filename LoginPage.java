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
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class LoginPage extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;
    private Timer shakeTimer;
    private int shakeOffset = 0;
    private final int PANEL_WIDTH = 600;
    private final int PANEL_HEIGHT = 500;

    public LoginPage() {
        // Frame setup
        setTitle("Cafe Management - Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        getContentPane().setBackground(new Color(245, 241, 235));
        
        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = (int)screenSize.getWidth();
        int screenHeight = (int)screenSize.getHeight();
        
        // Calculate center position
        int panelX = (screenWidth - PANEL_WIDTH) / 2;
        int panelY = (screenHeight - PANEL_HEIGHT) / 2;

        // Background with overlay
        JLabel background = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D)g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(0, 0, 0, 100));
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setBounds(0, 0, screenWidth, screenHeight);
        add(background);

        // Main panel with rounded corners
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D)g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(0, 0, new Color(255, 255, 255, 220), 
                                        0, getHeight(), new Color(255, 255, 255, 180));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                g2d.setStroke(new BasicStroke(2));
                g2d.setColor(new Color(101, 67, 33, 150));
                g2d.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 30, 30);
            }
        };
        mainPanel.setBounds(panelX, panelY, PANEL_WIDTH, PANEL_HEIGHT);
        mainPanel.setLayout(null);
        mainPanel.setOpaque(false);
        background.add(mainPanel);

        // Title with shadow
        JLabel titleLabel = new JLabel("Cafe Management");
        titleLabel.setFont(new Font("Brush Script MT", Font.BOLD, 48));
        titleLabel.setBounds(0, 40, PANEL_WIDTH, 60);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(new Color(101, 67, 33));
        mainPanel.add(titleLabel);

        // Username field with label
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        usernameLabel.setBounds(50, 120, 100, 30);
        usernameLabel.setForeground(new Color(101, 67, 33));
        mainPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 120, PANEL_WIDTH-210, 40);
        styleTextField(usernameField);
        mainPanel.add(usernameField);

        // Password field with label
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passwordLabel.setBounds(50, 180, 100, 30);
        passwordLabel.setForeground(new Color(101, 67, 33));
        mainPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 180, PANEL_WIDTH-210, 40);
        styleTextField(passwordField);
        mainPanel.add(passwordField);

        // Login button
        loginButton = new JButton("LOGIN") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D)g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                super.paintComponent(g);
            }
        };
        loginButton.setBounds((PANEL_WIDTH-200)/2, 250, 200, 50);
        loginButton.setFont(new Font("Arial", Font.BOLD, 20));
        loginButton.setBackground(new Color(101, 67, 33));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(this);
        
        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(139, 69, 19));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(101, 67, 33));
            }
        });
        mainPanel.add(loginButton);

        // Message label
        messageLabel = new JLabel("", JLabel.CENTER);
        messageLabel.setBounds(50, 320, PANEL_WIDTH-100, 40);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        messageLabel.setForeground(new Color(220, 53, 69));
        messageLabel.setVisible(false);
        mainPanel.add(messageLabel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void styleTextField(JComponent field) {
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBackground(new Color(255, 255, 255, 200));
        field.setForeground(new Color(50, 50, 50));
        
        Border defaultBorder = BorderFactory.createCompoundBorder(
            new RoundBorder(new Color(101, 67, 33), 1, 8),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );
        
        Border focusBorder = BorderFactory.createCompoundBorder(
            new RoundBorder(new Color(255, 153, 51), 2, 8),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );
        
        field.setBorder(defaultBorder);
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(focusBorder);
            }
            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(defaultBorder);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if(username.equals("admin") && password.equals("admin123")) {
            Timer fadeTimer = new Timer(20, new ActionListener() {
                float opacity = 1.0f;
                @Override
                public void actionPerformed(ActionEvent e) {
                    opacity -= 0.05f;
                    if(opacity <= 0) {
                        ((Timer)e.getSource()).stop();
                        dispose();
                        new DashboardPage();
                    } else {
                        setOpacity(opacity);
                    }
                }
            });
            fadeTimer.start();
        } else {
            messageLabel.setText("Invalid username or password!");
            messageLabel.setVisible(true);
            
            if(shakeTimer != null && shakeTimer.isRunning()) {
                shakeTimer.stop();
            }
            
            shakeTimer = new Timer(10, new ActionListener() {
                int count = 0;
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(count < 10) {
                        shakeOffset = (count % 2 == 0) ? 5 : -5;
                        setLocation(getX() + shakeOffset, getY());
                        count++;
                    } else {
                        ((Timer)e.getSource()).stop();
                        setLocation(getX() - shakeOffset, getY());
                    }
                }
            });
            shakeTimer.start();
        }
    }

    class RoundBorder implements Border {
        private Color color;
        private int thickness;
        private int radius;
        
        public RoundBorder(Color color, int thickness, int radius) {
            this.color = color;
            this.thickness = thickness;
            this.radius = radius;
        }
        
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D)g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(thickness));
            g2.drawRoundRect(x, y, width-1, height-1, radius, radius);
        }
        
        public Insets getBorderInsets(Component c) {
            return new Insets(thickness, thickness, thickness, thickness);
        }
        
        public boolean isBorderOpaque() {
            return false;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginPage();
        });
    }
}