package models;
import java.time.LocalDateTime;

public class Report {
    private int reportID;
    private String reportType; // "Visitor" or "Incident"
    private LocalDateTime date;
    private String reportCategory;
    private int generatedBy; // Supervisor ID

    public Report(int reportID, String reportType, String reportCategory, int generatedBy) {
        this.reportID = reportID;
        this.reportType = reportType;
        this.reportCategory = reportCategory;
        this.generatedBy = generatedBy;
        this.date = LocalDateTime.now();
    }
}