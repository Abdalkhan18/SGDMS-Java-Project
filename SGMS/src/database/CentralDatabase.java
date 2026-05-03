package database;

import models.*;
import java.util.ArrayList;
import java.util.List;

// SINGLETON PATTERN: Ensures the whole app shares exactly one database instance.
public class CentralDatabase {
    
    private static CentralDatabase instance;
    
    // In-memory lists to store our data
    public List<User> users;
    public List<Visitor> visitors;
    public List<Vehicle> vehicles;
    public List<EntryLog> entryLogs;
    public List<IncidentReport> incidentReports;

    // Private constructor to prevent anyone else from creating a new database
    private CentralDatabase() {
        users = new ArrayList<>();
        visitors = new ArrayList<>();
        vehicles = new ArrayList<>();
        entryLogs = new ArrayList<>();
        incidentReports = new ArrayList<>();
        
        // Let's create a default Admin so we can log in later!
        users.add(new Admin(1, "System Admin", "admin", "admin123", "03001234567"));
        users.add(new Supervisor(2, "Head Supervisor", "super", "super123", "Security Dept"));
    }
        

    // The only way to get the database instance
    public static CentralDatabase getInstance() {
        if (instance == null) {
            instance = new CentralDatabase();
        }
        return instance;
    }
}