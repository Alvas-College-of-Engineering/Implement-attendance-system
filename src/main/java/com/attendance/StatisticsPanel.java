package com.attendance;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Panel for viewing attendance statistics
 */
public class StatisticsPanel extends JPanel {
    private AttendanceSystem system;
    private JPanel statsPanel;
    private JButton refreshButton;

    public StatisticsPanel(AttendanceSystem system) {
        this.system = system;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeUI();
        loadStatistics();
    }

    private void initializeUI() {
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.addActionListener(e -> loadStatistics());
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.NORTH);

        // Stats panel
        statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(statsPanel);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadStatistics() {
        statsPanel.removeAll();
        List<Person> persons = system.getPersons();

        if (persons.isEmpty()) {
            JLabel noDataLabel = new JLabel("No persons in the system");
            noDataLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            statsPanel.add(noDataLabel);
        } else {
            for (Person person : persons) {
                JPanel personPanel = createPersonStatPanel(person);
                statsPanel.add(personPanel);
                statsPanel.add(Box.createVerticalStrut(10));
            }
        }

        statsPanel.revalidate();
        statsPanel.repaint();
    }

    private JPanel createPersonStatPanel(Person person) {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(person.getName() + " (" + person.getId() + ")"));
        panel.setBackground(new Color(240, 240, 240));

        double attendancePercentage = system.getAttendancePercentage(person.getId());
        int absentDays = system.getAbsentDays(person.getId());
        List<AttendanceRecord> personRecords = system.getRecordsForPerson(person.getId());
        int totalDays = personRecords.size();
        int presentDays = (int) personRecords.stream().filter(AttendanceRecord::isPresent).count();

        // Attendance percentage
        panel.add(new JLabel("Attendance %:"));
        JLabel percentLabel = new JLabel(String.format("%.2f%%", attendancePercentage));
        percentLabel.setFont(new Font("Arial", Font.BOLD, 12));
        percentLabel.setForeground(attendancePercentage >= 75 ? Color.GREEN : Color.RED);
        panel.add(percentLabel);

        // Total days
        panel.add(new JLabel("Total Days:"));
        JLabel totalLabel = new JLabel(String.valueOf(totalDays));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(totalLabel);

        // Present days
        panel.add(new JLabel("Present Days:"));
        JLabel presentLabel = new JLabel(String.valueOf(presentDays));
        presentLabel.setFont(new Font("Arial", Font.BOLD, 12));
        presentLabel.setForeground(Color.GREEN);
        panel.add(presentLabel);

        // Absent days
        panel.add(new JLabel("Absent Days:"));
        JLabel absentLabel = new JLabel(String.valueOf(absentDays));
        absentLabel.setFont(new Font("Arial", Font.BOLD, 12));
        absentLabel.setForeground(Color.RED);
        panel.add(absentLabel);

        // Type
        panel.add(new JLabel("Type:"));
        JLabel typeLabel = new JLabel(person.getType());
        typeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(typeLabel);

        return panel;
    }
}
