package model;

// INHERITANCE (level 2): Admin extends User, which extends Person.
public class Admin extends User {

    // Admin uses the same full-data constructor style as User.
    public Admin(int id, String username, String password) {
        super(id, username, password);
    }

    // METHOD OVERRIDING: an Admin returns a different role than a normal User.
    @Override
    public String getRole() {
        return "ADMIN";
    }
}
