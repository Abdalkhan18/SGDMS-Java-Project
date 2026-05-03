package views;

import controllers.GuardController;
import models.EntryLog;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GuardDashboard extends JFrame {
    private GuardController guardController;
    private User loggedInGuard;
    private JTextArea logDisplayArea;

    public GuardDashboard(User user) {
        this.loggedInGuard = user;
        this.guardController = new GuardController();

        setTitle("Guard Dashboard - Logged in as: " + user.getName());
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOP PANEL ---
        JLabel welcomeText = new JLabel("Active Security Gate Operations", SwingConstants.CENTER);
        welcomeText.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcomeText, BorderLayout.NORTH);

        // --- CENTER PANEL (Display Active Entries) ---
        logDisplayArea = new JTextArea();
        logDisplayArea.setEditable(false);
        logDisplayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(logDisplayArea);
        add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM PANEL (Buttons) ---
        JPanel buttonPanel = new JPanel();
        JButton newEntryBtn = new JButton("New Entry");
        JButton exitBtn = new JButton("Record Exit");
        JButton incidentBtn = new JButton("Log Incident");
        JButton logoutBtn = new JButton("Logout");

        buttonPanel.add(newEntryBtn);
        buttonPanel.add(exitBtn);
        buttonPanel.add(incidentBtn);
        buttonPanel.add(logoutBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---
        newEntryBtn.addActionListener(e -> showNewEntryForm());
        exitBtn.addActionListener(e -> showExitForm());
        incidentBtn.addActionListener(e -> showIncidentForm());
        logoutBtn.addActionListener(e -> {
            new LoginView().setVisible(true);
            this.dispose();
        });

        refreshActiveLogs();
    }

    private void refreshActiveLogs() {
        logDisplayArea.setText("--- CURRENTLY ON PREMISES ---\n\n");
        List<EntryLog> activeLogs = guardController.getActiveEntries();
        
        if (activeLogs.isEmpty()) {
            logDisplayArea.append("No active visitors inside right now.\n");
        } else {
            for (EntryLog log : activeLogs) {
                String vehicleStatus = (log.getVehiclePlate() != null) ? log.getVehiclePlate() : "Walk-in";
                logDisplayArea.append("Entry ID: " + log.getEntryID() + 
                                      " | Visitor ID: " + log.getVisitorID() + 
                                      " | Vehicle: " + vehicleStatus + 
                                      " | Time In: " + log.getEntryTime().getHour() + ":" + log.getEntryTime().getMinute() + "\n");
            }
        }
    }

    private void showNewEntryForm() {
        JTextField nameField = new JTextField();
        JTextField cnicField = new JTextField();
        JTextField contactField = new JTextField();
        JCheckBox vehicleCheck = new JCheckBox("Visitor has a vehicle");
        JTextField plateField = new JTextField("N/A");
        JTextField typeField = new JTextField("N/A");

        Object[] message = {
            "Visitor Name:", nameField,
            "CNIC:", cnicField,
            "Contact #:", contactField,
            vehicleCheck,
            "Vehicle Plate (if applicable):", plateField,
            "Vehicle Type (e.g., Car, Bike):", typeField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "New Visitor Entry", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION) {
            guardController.recordEntry(
                loggedInGuard.getUserID(), 
                nameField.getText(), 
                cnicField.getText(), 
                contactField.getText(),
                vehicleCheck.isSelected(),
                plateField.getText(),
                typeField.getText(),
                nameField.getText() // Assuming visitor is the driver for simplicity
            );
            JOptionPane.showMessageDialog(this, "Entry Recorded Successfully!");
            refreshActiveLogs();
        }
    }

    private void showExitForm() {
        String entryIdStr = JOptionPane.showInputDialog(this, "Enter the 'Entry ID' of the visitor leaving:");
        if (entryIdStr != null && !entryIdStr.trim().isEmpty()) {
            try {
                int entryId = Integer.parseInt(entryIdStr);
                boolean success = guardController.updateExit(entryId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Exit time updated!");
                    refreshActiveLogs(); // They will disappear from the list!
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Entry ID or already exited.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showIncidentForm() {
        String[] types = {"Theft", "Unauthorized Access", "Property Damage", "Other"};
        JComboBox<String> typeDropdown = new JComboBox<>(types);
        JTextArea descArea = new JTextArea(5, 20);
        
        Object[] message = {
            "Incident Type:", typeDropdown,
            "Description:", new JScrollPane(descArea)
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Log Security Incident", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION) {
            guardController.recordIncident(loggedInGuard.getUserID(), typeDropdown.getSelectedItem().toString(), descArea.getText());
            JOptionPane.showMessageDialog(this, "Incident Reported and sent to Supervisor.");
        }
    }
}