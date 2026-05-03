package models;

public class Visitor {
    private int visitorID;
    private String name;
    private String cnic;
    private String contact;

    public Visitor(int visitorID, String name, String cnic, String contact) {
        this.visitorID = visitorID;
        this.name = name;
        this.cnic = cnic;
        this.contact = contact;
    }

    public int getVisitorID() { return visitorID; }
    public String getName() { return name; }
    public String getCnic() { return cnic; }
    public String getContact() { return contact; }
}