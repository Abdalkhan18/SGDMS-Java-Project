package models;
import java.time.LocalDateTime;

public class EntryLog {
    private int entryID;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime; // Can be null if they haven't left yet
    private int guardID;
    private int visitorID;
    private String vehiclePlate; // Can be null if no vehicle

    public EntryLog(int entryID, int guardID, int visitorID, String vehiclePlate) {
        this.entryID = entryID;
        this.entryTime = LocalDateTime.now(); // Auto-records current time
        this.guardID = guardID;
        this.visitorID = visitorID;
        this.vehiclePlate = vehiclePlate;
    }

    public void updateExitTime() {
        this.exitTime = LocalDateTime.now();
    }

    // Getters
    public int getEntryID() { return entryID; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public int getVisitorID() { return visitorID; }
    public String getVehiclePlate() { return vehiclePlate; }
}