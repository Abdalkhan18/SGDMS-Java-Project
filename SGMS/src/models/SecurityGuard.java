package models;

public class SecurityGuard extends User {
    private String shift;
    private String contact;

    public SecurityGuard(int guardID, String name, String username, String password, String shift, String contact) {
        super(guardID, name, username, password, "Guard");
        this.shift = shift;
        this.contact = contact;
    }

    public String getShift() { return shift; }
    public String getContact() { return contact; }
    
    public void setShift(String shift) { this.shift = shift; }
    public void setContact(String contact) { this.contact = contact; }
}