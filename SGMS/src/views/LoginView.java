package views;

import controllers.AuthController;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private AuthController authController;

    public LoginView() {
        authController = new AuthController();

        setTitle("SGDMS - Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centers window on your screen
        setLayout(new GridLayout(4, 1, 10, 10));

        JPanel userPanel = new JPanel();
        userPanel.add(new JLabel("Username:"));
        usernameField = new JTextField(15);
        userPanel.add(usernameField);

        JPanel passPanel = new JPanel();
        passPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField(15);
        passPanel.add(passwordField);

        JPanel btnPanel = new JPanel();
        loginButton = new JButton("Login");
        btnPanel.add(loginButton);

        add(new JLabel("Security Guard Data Management System", SwingConstants.CENTER));
        add(userPanel);
        add(passPanel);
        add(btnPanel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        User loggedInUser = authController.authenticate(username, password);

        if (loggedInUser != null) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            
            // --- ROUTING LOGIC: Check role and open the correct dashboard ---
            if (loggedInUser.getRole().equals("Admin")) {
                new AdminDashboard(loggedInUser).setVisible(true);
            } else if (loggedInUser.getRole().equals("Guard")) {
                new GuardDashboard(loggedInUser).setVisible(true);
            } else if (loggedInUser.getRole().equals("Supervisor")) {
                new SupervisorDashboard(loggedInUser).setVisible(true);
            }
            
            this.dispose(); // Closes the login window so you don't have two windows open!

        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials.", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}