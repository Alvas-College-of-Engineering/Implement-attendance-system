package com.attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * Panel for viewing attendance records in table format
 */
public class RecordsPanel extends JPanel {
    private AttendanceSystem system;
    private JTable recordsTable;
    private DefaultTableModel tableModel;
    private JButton refreshButton;

    public RecordsPanel(AttendanceSystem system) {
        this.system = system;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeUI();
        loadRecords();
    }

    private void initializeUI() {
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.addActionListener(e -> loadRecords());
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.NORTH);

        // Table
        String[] columnNames = {"Person ID", "Name", "Date", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        recordsTable = new JTable(tableModel);
        recordsTable.setFont(new Font("Arial", Font.PLAIN, 11));
        recordsTable.setRowHeight(25);
        recordsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Style the table header
        JTableHeader header = recordsTable.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 12));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(recordsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadRecords() {
        tableModel.setRowCount(0);
        List<AttendanceRecord> records = system.getRecords();
        
        // Create a map of person IDs to names for quick lookup
        Map<String, String> personNameMap = new java.util.HashMap<>();
        for (Person person : system.getPersons()) {
            personNameMap.put(person.getId(), person.getName());
        }

        for (AttendanceRecord record : records) {
            String status = record.isPresent() ? "y" : "n";
            String personName = personNameMap.getOrDefault(record.getPersonId(), "Unknown");
            tableModel.addRow(new Object[]{
                record.getPersonId(),
                personName,
                record.getDate(),
                status
            });
        }
    }
}
