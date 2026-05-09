package com.attendance;

import javax.swing.*;
import java.awt.*;

/**
 * Dashboard panel showing overview and quick actions
 */
public class DashboardPanel extends JPanel {
    private AttendanceSystem system;

    public DashboardPanel(AttendanceSystem system) {
        this.system = system;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initializeUI();
    }

    private void initializeUI() {
        // Title
        JLabel titleLabel = new JLabel("Attendance Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        // Center panel with info
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        centerPanel.setBorder(BorderFactory.createTitledBorder("System Overview"));

        // Total persons
        int totalPersons = system.getPersons().size();
        JPanel personPanel = createInfoPanel("Total Persons", String.valueOf(totalPersons), new Color(70, 130, 180));
        centerPanel.add(personPanel);

        // Total records
        int totalRecords = system.getRecords().size();
        JPanel recordsPanel = createInfoPanel("Total Records", String.valueOf(totalRecords), new Color(34, 139, 34));
        centerPanel.add(recordsPanel);

        // Present count
        long presentCount = system.getRecords().stream().filter(AttendanceRecord::isPresent).count();
        JPanel presentPanel = createInfoPanel("Present Count", String.valueOf(presentCount), new Color(0, 128, 0));
        centerPanel.add(presentPanel);

        // Absent count
        long absentCount = system.getRecords().stream().filter(r -> !r.isPresent()).count();
        JPanel absentPanel = createInfoPanel("Absent Count", String.valueOf(absentCount), new Color(220, 20, 60));
        centerPanel.add(absentPanel);

        add(centerPanel, BorderLayout.CENTER);

        // Instructions
        JPanel instructionPanel = new JPanel(new BorderLayout());
        instructionPanel.setBorder(BorderFactory.createTitledBorder("Quick Tips"));
        JTextArea tips = new JTextArea(
            "1. Add Person: Register new students or employees\n" +
            "2. Mark Attendance: Record attendance for a specific person and date\n" +
            "3. Records: View all attendance records in table format\n" +
            "4. Statistics: Check attendance percentages and absent days\n" +
            "5. Use keyboard shortcuts: S/E for Student/Employee, y/n for present/absent"
        );
        tips.setEditable(false);
        tips.setLineWrap(true);
        tips.setWrapStyleWord(true);
        tips.setFont(new Font("Arial", Font.PLAIN, 12));
        instructionPanel.add(new JScrollPane(tips), BorderLayout.CENTER);
        add(instructionPanel, BorderLayout.SOUTH);
    }

    private JPanel createInfoPanel(String title, String value, Color bgColor) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createRaisedBevelBorder());

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titleLabel, BorderLayout.NORTH);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(valueLabel, BorderLayout.CENTER);

        return panel;
    }
}
