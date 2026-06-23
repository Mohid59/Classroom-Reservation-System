package model;

// INHERITANCE (level 1): User extends Person.
public class User extends Person {

    // METHOD OVERLOADING: two constructors with different parameter lists.

    // Constructor 1: only username and password (used at login time)
    public User(String username, String password) {
        super(0, username, password);
    }

    // Constructor 2: full data (used when reading a row from the database)
    public User(int id, String username, String password) {
        super(id, username, password);
    }

    // METHOD OVERRIDING: give Person's abstract getRole() a real body.
    @Override
    public String getRole() {
        return "USER";
    }

    // METHOD OVERRIDING: override Object's toString() for a readable text.
    @Override
    public String toString() {
        return getRole() + ": " + getUsername();
    }
}
