package com.attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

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
        String[] columnNames = {"Person ID", "Date", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        recordsTable = new JTable(tableModel);
        recordsTable.setFont(new Font("Arial", Font.PLAIN, 11));
        recordsTable.setRowHeight(25);
        recordsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(recordsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadRecords() {
        tableModel.setRowCount(0);
        List<AttendanceRecord> records = system.getRecords();

        for (AttendanceRecord record : records) {
            String status = record.isPresent() ? "y" : "n";
            tableModel.addRow(new Object[]{
                record.getPersonId(),
                record.getDate(),
                status
            });
        }
    }
}
