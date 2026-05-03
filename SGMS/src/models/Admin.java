package models;

public class Admin extends User {
    private String contact;

    public Admin(int adminID, String name, String username, String password, String contact) {
        super(adminID, name, username, password, "Admin");
        this.contact = contact;
    }
    
    public String getContact() { return contact; }
}