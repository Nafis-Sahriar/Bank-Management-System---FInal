package model;

/*
 * User class extends Person
 * It inherits id, name, email
 */
public class User extends Person {

    // Additional fields for User
    private String password;
    private String role;   // ADMIN or CUSTOMER

    /*
     * Default constructor
     */
    public User() {
        super(); // calls Person default constructor
    }

    /*
     * Parameterized constructor
     */
    public User(int id, String name, String email, String password, String role) {
        super(id, name, email); // initialize parent fields
        this.password = password;
        this.role = role;
    }

    /*
     * Getter methods
     */
    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    /*
     * Setter methods
     */
    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    /*
     * Convert object to file-friendly string
     */
    @Override
    public String toString() {
        // include parent data + user data
        return id + "," + name + "," + email + "," + password + "," + role;
    }
}