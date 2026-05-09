package com.attendance;

import javax.swing.*;
import java.awt.*;

/**
 * Panel for adding new persons (students/employees)
 */
public class AddPersonPanel extends JPanel {
    private AttendanceSystem system;
    private JTextField idField;
    private JTextField nameField;
    private JComboBox<String> typeCombo;
    private JTextArea statusArea;

    public AddPersonPanel(AttendanceSystem system) {
        this.system = system;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initializeUI();
    }

    private void initializeUI() {
        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Person"));

        // Person ID
        formPanel.add(new JLabel("Person ID:"));
        idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(idField);

        // Person Name
        formPanel.add(new JLabel("Person Name:"));
        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(nameField);

        // Person Type
        formPanel.add(new JLabel("Person Type:"));
        typeCombo = new JComboBox<>(new String[]{"STUDENT", "EMPLOYEE"});
        typeCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(typeCombo);

        // Button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Person");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.addActionListener(e -> addPerson());
        buttonPanel.add(addButton);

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

    private void addPerson() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String type = (String) typeCombo.getSelectedItem();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Person person = new Person(name, id, type);
            system.addPerson(person);
            statusArea.append("✓ Added: " + name + " (" + id + ") - " + type + "\n");
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding person: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        typeCombo.setSelectedIndex(0);
        idField.requestFocus();
    }
}
