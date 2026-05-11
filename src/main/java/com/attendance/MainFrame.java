package com.attendance;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Main GUI frame for the Attendance System application
 */
public class MainFrame extends JFrame {
    private AttendanceSystem system;
    private JTabbedPane tabbedPane;

    public MainFrame() {
        setTitle("Attendance Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        // Initialize system
        system = new AttendanceSystem();

        // Create menu bar
        createMenuBar();

        // Create background panel
        BackgroundPanel backgroundPanel = new BackgroundPanel();
        setContentPane(backgroundPanel);

        // Create tabbed pane
        tabbedPane = new JTabbedPane();

        // Add tabs
        tabbedPane.addTab("Dashboard", new DashboardPanel(system));
        tabbedPane.addTab("Add Person", new AddPersonPanel(system));
        tabbedPane.addTab("Mark Attendance", new MarkAttendancePanel(system));
        tabbedPane.addTab("Records", new RecordsPanel(system));
        tabbedPane.addTab("Statistics", new StatisticsPanel(system));

        backgroundPanel.setLayout(new BorderLayout());
        backgroundPanel.add(tabbedPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(this,
            "Attendance Management System\n" +
            "Version 1.0\n\n" +
            "A comprehensive system to manage student/employee attendance.",
            "About",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Custom JPanel with background image
     */
    private static class BackgroundPanel extends JPanel {
        private BufferedImage backgroundImage;

        public BackgroundPanel() {
            try {
                // Try to load background.jpg from resources
                var inputStream = getClass().getResourceAsStream("/background.jpg");
                if (inputStream != null) {
                    backgroundImage = ImageIO.read(inputStream);
                } else {
                    System.out.println("Background image not found in resources.");
                    backgroundImage = null;
                }
            } catch (IOException e) {
                System.out.println("Error loading background image: " + e.getMessage());
                backgroundImage = null;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            if (backgroundImage != null) {
                // Draw background image scaled to fit the panel
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            } else {
                // Default gradient background
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, new Color(230, 230, 250), 0, getHeight(), new Color(173, 216, 230));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }
}
