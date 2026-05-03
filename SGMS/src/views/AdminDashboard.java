package views;

import controllers.AdminController;
import models.SecurityGuard;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {
    private AdminController adminController;
    private JTextArea guardDisplayArea; 

    public AdminDashboard(User user) {
        adminController = new AdminController();

        setTitle("Admin Dashboard - Logged in as: " + user.getName());
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOP PANEL ---
        JLabel welcomeText = new JLabel("Guard Management System", SwingConstants.CENTER);
        welcomeText.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcomeText, BorderLayout.NORTH);

        // --- CENTER PANEL (Display) ---
        guardDisplayArea = new JTextArea();
        guardDisplayArea.setEditable(false); 
        guardDisplayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(guardDisplayArea); 
        add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM PANEL (Buttons) ---
        JPanel buttonPanel = new JPanel();
        JButton viewButton = new JButton("View All Guards");
        JButton addGuardButton = new JButton("Add New Guard");
        JButton logoutButton = new JButton("Logout");

        buttonPanel.add(viewButton);
        buttonPanel.add(addGuardButton);
        buttonPanel.add(logoutButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---
        viewButton.addActionListener(e -> refreshGuardList());
        addGuardButton.addActionListener(e -> showAddGuardForm());
        logoutButton.addActionListener(e -> {
            new LoginView().setVisible(true);
            this.dispose();
        });

        // Load the list immediately when the window opens
        refreshGuardList();
    }

    private void refreshGuardList() {
        guardDisplayArea.setText("--- CURRENT SECURITY GUARDS ---\n\n");
        List<SecurityGuard> guards = adminController.getAllGuards();
        
        if (guards.isEmpty()) {
            guardDisplayArea.append("No guards currently in the system.\n");
        } else {
            for (SecurityGuard g : guards) {
                guardDisplayArea.append("Name: " + g.getName() + " | User: " + g.getUsername() + " | Shift: " + g.getShift() + "\n");
            }
        }
    }

    private void showAddGuardForm() {
        JTextField nameField = new JTextField();
        JTextField userField = new JTextField();
        JTextField passField = new JPasswordField();
        String[] shifts = {"Morning", "Evening", "Night"};
        JComboBox<String> shiftDropdown = new JComboBox<>(shifts);
        JTextField contactField = new JTextField();

        Object[] message = {
            "Full Name:", nameField,
            "Username:", userField,
            "Password:", passField,
            "Shift:", shiftDropdown,
            "Contact Number:", contactField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Register New Guard", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION) {
            adminController.addGuard(
                nameField.getText(), 
                userField.getText(), 
                passField.getText(), 
                shiftDropdown.getSelectedItem().toString(), 
                contactField.getText()
            );
            JOptionPane.showMessageDialog(this, "Guard Added Successfully!");
            refreshGuardList(); 
        }
    }
}