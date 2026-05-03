package models;
import java.time.LocalDateTime;

public class IncidentReport {
    private int reportID;
    private String type;
    private String description;
    private LocalDateTime date;
    private String status;
    private int guardID;

    public IncidentReport(int reportID, String type, String description, int guardID) {
        this.reportID = reportID;
        this.type = type;
        this.description = description;
        this.guardID = guardID;
        this.date = LocalDateTime.now();
        this.status = "Open"; // Default status
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    public int getReportID() { return reportID; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public String getStatus() { return status; }
}
