package com.attendance;

import javax.swing.*;
import java.awt.*;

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

        // Create tabbed pane
        tabbedPane = new JTabbedPane();

        // Add tabs
        tabbedPane.addTab("Dashboard", new DashboardPanel(system));
        tabbedPane.addTab("Add Person", new AddPersonPanel(system));
        tabbedPane.addTab("Mark Attendance", new MarkAttendancePanel(system));
        tabbedPane.addTab("Records", new RecordsPanel(system));
        tabbedPane.addTab("Statistics", new StatisticsPanel(system));

        add(tabbedPane);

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
}
