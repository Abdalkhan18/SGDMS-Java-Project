package controllers;

import database.CentralDatabase;
import models.SecurityGuard;
import models.User;

import java.util.ArrayList;
import java.util.List;

public class AdminController {
    private CentralDatabase db;

    public AdminController() {
        this.db = CentralDatabase.getInstance();
    }

    // CREATE: Adds a new guard to our database
    public void addGuard(String name, String username, String password, String shift, String contact) {
        // Generate a random ID for the guard
        int newId = (int) (Math.random() * 10000); 
        
        SecurityGuard newGuard = new SecurityGuard(newId, name, username, password, shift, contact);
        db.users.add(newGuard);
    }

    // READ: Gets a list of ONLY the security guards
    public List<SecurityGuard> getAllGuards() {
        List<SecurityGuard> guards = new ArrayList<>();
        for (User u : db.users) {
            if (u instanceof SecurityGuard) {
                guards.add((SecurityGuard) u);
            }
        }
        return guards;
    }
}
