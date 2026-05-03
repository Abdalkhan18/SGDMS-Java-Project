package controllers;

import database.CentralDatabase;
import models.*;

import java.util.ArrayList;
import java.util.List;

public class GuardController {
    private CentralDatabase db;

    public GuardController() {
        this.db = CentralDatabase.getInstance();
    }

    // CREATE: Records a visitor, an optional vehicle, and links them in an EntryLog
    public void recordEntry(int guardID, String visName, String visCnic, String visContact, 
                            boolean hasVehicle, String plate, String type, String driverName) {
        
        // 1. Create Visitor
        int visitorId = (int) (Math.random() * 10000);
        Visitor newVisitor = new Visitor(visitorId, visName, visCnic, visContact);
        db.visitors.add(newVisitor);

        // 2. Create Vehicle (if they have one)
        String vehiclePlate = null;
        if (hasVehicle) {
            Vehicle newVehicle = new Vehicle(plate, type, driverName, visContact);
            db.vehicles.add(newVehicle);
            vehiclePlate = plate;
        }

        // 3. Create the Entry Log to tie it all together
        int entryId = (int) (Math.random() * 10000);
        EntryLog log = new EntryLog(entryId, guardID, visitorId, vehiclePlate);
        db.entryLogs.add(log);
    }

    // READ: Get only the people who are currently inside (Exit Time is null)
    public List<EntryLog> getActiveEntries() {
        List<EntryLog> activeLogs = new ArrayList<>();
        for (EntryLog log : db.entryLogs) {
            if (log.getExitTime() == null) {
                activeLogs.add(log);
            }
        }
        return activeLogs;
    }

    // UPDATE: Set the exit time for a specific entry
    public boolean updateExit(int entryId) {
        for (EntryLog log : db.entryLogs) {
            if (log.getEntryID() == entryId && log.getExitTime() == null) {
                log.updateExitTime(); // Sets the current time
                return true;
            }
        }
        return false; // Entry ID not found or already exited
    }

    // CREATE: Log an incident
    public void recordIncident(int guardID, String type, String description) {
        int reportId = (int) (Math.random() * 10000);
        IncidentReport incident = new IncidentReport(reportId, type, description, guardID);
        db.incidentReports.add(incident);
    }
}