package com.attendance;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Panel for marking attendance
 */
public class MarkAttendancePanel extends JPanel {
    private AttendanceSystem system;
    private JTextField personIdField;
    private JTextField dateField;
    private JComboBox<String> statusCombo;
    private JTextArea statusArea;

    public MarkAttendancePanel(AttendanceSystem system) {
        this.system = system;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initializeUI();
    }

    private void initializeUI() {
        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Mark Attendance"));

        // Person ID
        formPanel.add(new JLabel("Person ID:"));
        personIdField = new JTextField();
        personIdField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(personIdField);

        // Date
        formPanel.add(new JLabel("Date (yyyy-MM-dd):"));
        dateField = new JTextField();
        dateField.setFont(new Font("Arial", Font.PLAIN, 12));
        dateField.setText(LocalDate.now().toString());
        formPanel.add(dateField);

        // Status
        formPanel.add(new JLabel("Status:"));
        statusCombo = new JComboBox<>(new String[]{"PRESENT", "ABSENT"});
        statusCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(statusCombo);

        // Button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton markButton = new JButton("Mark Attendance");
        markButton.setFont(new Font("Arial", Font.BOLD, 12));
        markButton.addActionListener(e -> markAttendance());
        buttonPanel.add(markButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.PLAIN, 12));
        clearButton.addActionListener(e -> clearFields());
        buttonPanel.add(clearButton);

        formPanel.add(new JLabel(""));
        formPanel.add(buttonPanel);

        add(formPanel, BorderLayout.NORTH);

        // Status area
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createTitledBorder("Status"));
        statusArea = new JTextArea(10, 40);
        statusArea.setEditable(false);
        statusArea.setFont(new Font("Arial", Font.PLAIN, 11));
        statusPanel.add(new JScrollPane(statusArea), BorderLayout.CENTER);
        add(statusPanel, BorderLayout.CENTER);
    }

    private void markAttendance() {
        String personId = personIdField.getText().trim();
        String dateStr = dateField.getText().trim();
        String statusStr = (String) statusCombo.getSelectedItem();
        boolean present = statusStr.equals("PRESENT");

        if (personId.isEmpty() || dateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            LocalDate date = LocalDate.parse(dateStr);
            system.markAttendance(personId, date, present);
            String statusDisplay = present ? "y" : "n";
            statusArea.append("✓ Marked: " + personId + " on " + date + " - " + statusDisplay + "\n");
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        personIdField.setText("");
        dateField.setText(LocalDate.now().toString());
        statusCombo.setSelectedIndex(0);
        personIdField.requestFocus();
    }
}
