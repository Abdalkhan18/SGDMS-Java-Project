package models;

public class Supervisor extends User {
    private String department;

    public Supervisor(int supervisorID, String name, String username, String password, String department) {
        super(supervisorID, name, username, password, "Supervisor");
        this.department = department;
    }

    public String getDepartment() { return department; }
}