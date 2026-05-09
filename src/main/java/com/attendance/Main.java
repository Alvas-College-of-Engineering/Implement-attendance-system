package com.attendance;

import javax.swing.*;

/**
 * Entry point for the Swing-based Attendance System application.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}
