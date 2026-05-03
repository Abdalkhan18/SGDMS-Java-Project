package models;

public class Vehicle {
    private String vehiclePlate;
    private String type;
    private String driverName;
    private String driverContact;

    public Vehicle(String vehiclePlate, String type, String driverName, String driverContact) {
        this.vehiclePlate = vehiclePlate;
        this.type = type;
        this.driverName = driverName;
        this.driverContact = driverContact;
    }

    public String getVehiclePlate() { return vehiclePlate; }
    public String getType() { return type; }
    public String getDriverName() { return driverName; }
}