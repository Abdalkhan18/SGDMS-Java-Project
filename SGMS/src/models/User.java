package models;

// Abstract because we never create a generic "User", only Admins, Guards, or Supervisors.
public abstract class User {
    protected int userID;
    protected String name;
    protected String username;
    protected String password;
    protected String role;

    public User(int userID, String name, String username, String password, String role) {
        this.userID = userID;
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters
    public int getUserID() { return userID; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    // Setters for updating information
    public void setName(String name) { this.name = name; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}