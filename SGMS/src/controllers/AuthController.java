package controllers;

import database.CentralDatabase;
import models.User;

public class AuthController {
    // GRASP Principle: Controller. This handles the login event logic.
    private CentralDatabase db;

    public AuthController() {
        // Singleton pattern: Grab the one and only database instance
        this.db = CentralDatabase.getInstance();
    }

    // Checks credentials and returns the User object if successful, or null if it fails
    public User authenticate(String username, String password) {
        for (User user : db.users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user; // Match found!
            }
        }
        return null; // No match found
    }
}