package views;

import controllers.SupervisorController;
import models.EntryLog;
import models.IncidentReport;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class SupervisorDashboard extends JFrame {
    private SupervisorController supervisorController;
    private JTextArea logDisplayArea;
    private JTextArea incidentDisplayArea;

    public SupervisorDashboard(User user) {
        this.supervisorController = new SupervisorController();

        setTitle("Supervisor Dashboard - Logged in as: " + user.getName());
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- TOP PANEL ---
        JLabel welcomeText = new JLabel("Security Oversight & Reporting", SwingConstants.CENTER);
        welcomeText.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcomeText, BorderLayout.NORTH);

        // --- TABS (The core of the Supervisor View) ---
        JTabbedPane tabbedPane = new JTabbedPane();

        // TAB 1: Activity Logs
        tabbedPane.addTab("Daily Activity Logs", createLogTab());

        // TAB 2: Incident Reports
        tabbedPane.addTab("Incident Reports", createIncidentTab());

        // TAB 3: Generation/Reporting
        tabbedPane.addTab("Generate Reports", createReportTab());

        add(tabbedPane, BorderLayout.CENTER);

        // --- BOTTOM PANEL ---
        JPanel bottomPanel = new JPanel();
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginView().setVisible(true);
            this.dispose();
        });
        bottomPanel.add(logoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Builds the first tab
    private JPanel createLogTab() {
        JPanel panel = new JPanel(new BorderLayout());
        logDisplayArea = new JTextArea();
        logDisplayArea.setEditable(false);
        panel.add(new JScrollPane(logDisplayArea), BorderLayout.CENTER);

        JButton loadTodayBtn = new JButton("Load Today's Logs");
        loadTodayBtn.addActionListener(e -> {
            List<EntryLog> logs = supervisorController.getLogsByDate(LocalDate.now());
            logDisplayArea.setText("--- TODAY's LOGS ---\n\n");
            if (logs.isEmpty()) logDisplayArea.append("No entries found for today.\n");
            for (EntryLog log : logs) {
                String exitStr = (log.getExitTime() == null) ? "Still Inside" : log.getExitTime().getHour() + ":" + log.getExitTime().getMinute();
                logDisplayArea.append("Entry ID: " + log.getEntryID() + " | In: " + log.getEntryTime().getHour() + ":" + log.getEntryTime().getMinute() + " | Out: " + exitStr + "\n");
            }
        });
        panel.add(loadTodayBtn, BorderLayout.SOUTH);
        return panel;
    }

    // Builds the second tab
    private JPanel createIncidentTab() {
        JPanel panel = new JPanel(new BorderLayout());
        incidentDisplayArea = new JTextArea();
        incidentDisplayArea.setEditable(false);
        panel.add(new JScrollPane(incidentDisplayArea), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton loadIncidentsBtn = new JButton("Load Incidents");
        JButton resolveBtn = new JButton("Mark as Resolved");

        loadIncidentsBtn.addActionListener(e -> refreshIncidents());
        resolveBtn.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Enter Report ID to resolve:");
            if (idStr != null) {
                try {
                    if (supervisorController.resolveIncident(Integer.parseInt(idStr))) {
                        JOptionPane.showMessageDialog(this, "Incident Resolved!");
                        refreshIncidents();
                    } else {
                        JOptionPane.showMessageDialog(this, "Report ID not found.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid ID.");
                }
            }
        });

        btnPanel.add(loadIncidentsBtn);
        btnPanel.add(resolveBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    // Helper for Incident Tab
    private void refreshIncidents() {
        incidentDisplayArea.setText("--- INCIDENT REPORTS ---\n\n");
        for (IncidentReport inc : supervisorController.getAllIncidents()) {
            incidentDisplayArea.append("ID: " + inc.getReportID() + " | Status: [" + inc.getStatus() + "] | Type: " + inc.getType() + "\nDesc: " + inc.getDescription() + "\n\n");
        }
    }

    // Builds the third tab
    private JPanel createReportTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea reportArea = new JTextArea("Click below to generate a summary for today.");
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);

        JButton generateBtn = new JButton("Generate Today's Summary");
        generateBtn.addActionListener(e -> {
            String report = supervisorController.generateDailySummary(LocalDate.now());
            reportArea.setText(report);
        });
        panel.add(generateBtn, BorderLayout.SOUTH);
        return panel;
    }
}