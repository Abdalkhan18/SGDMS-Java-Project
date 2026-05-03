package controllers;

import database.CentralDatabase;
import models.EntryLog;
import models.IncidentReport;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SupervisorController {
    private CentralDatabase db;

    public SupervisorController() {
        this.db = CentralDatabase.getInstance();
    }

    // READ: Get all entry logs for a specific date
    public List<EntryLog> getLogsByDate(LocalDate targetDate) {
        List<EntryLog> filteredLogs = new ArrayList<>();
        for (EntryLog log : db.entryLogs) {
            // Check if the log's date matches the target date
            if (log.getEntryTime().toLocalDate().equals(targetDate)) {
                filteredLogs.add(log);
            }
        }
        return filteredLogs;
    }

    // READ: Get all incident reports
    public List<IncidentReport> getAllIncidents() {
        return db.incidentReports;
    }

    // UPDATE: Change an incident status to "Resolved"
    public boolean resolveIncident(int reportID) {
        for (IncidentReport incident : db.incidentReports) {
            if (incident.getReportID() == reportID) {
                incident.updateStatus("Resolved");
                return true;
            }
        }
        return false; // Not found
    }

    // GENERATE: Create a text summary for a specific date
    public String generateDailySummary(LocalDate date) {
        List<EntryLog> dailyLogs = getLogsByDate(date);
        int totalVisitors = dailyLogs.size();
        int totalVehicles = 0;

        for (EntryLog log : dailyLogs) {
            if (log.getVehiclePlate() != null) {
                totalVehicles++;
            }
        }

        return "--- DAILY SECURITY REPORT ---\n" +
               "Date: " + date.toString() + "\n" +
               "Total Visitors Logged: " + totalVisitors + "\n" +
               "Total Vehicles Logged: " + totalVehicles + "\n" +
               "-----------------------------";
    }
}
