package model;

/*
 * Person is a base (parent) class
 * It contains common information that can be reused
 */
public class Person {

    // Instance variables (each object will have its own copy)
    protected int id;
    protected String name;
    protected String email;

    /*
     * Default constructor
     * Used when no values are passed
     */
    public Person() {
    }

    /*
     * Parameterized constructor
     * Used to initialize object with values
     */
    public Person(int id, String name, String email) {
        this.id = id;         // this.id refers to current object's id
        this.name = name;
        this.email = email;
    }

    /*
     * Getter methods (to read values)
     */
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    /*
     * Setter methods (to update values)
     */
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /*
     * toString method
     * Useful for debugging and printing object
     */
    @Override
    public String toString() {
        return id + "," + name + "," + email;
    }
}