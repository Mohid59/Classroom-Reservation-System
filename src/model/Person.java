package model;

// ABSTRACTION: Person is an abstract class. It cannot be turned into an object
// directly. Child classes (User, Admin) must complete it by giving getRole().
public abstract class Person {

    // ENCAPSULATION: fields are private. Outside code must use getters/setters.
    private int id;
    private String username;
    private String password;

    // Default constructor (needed by some child constructors)
    public Person() {
    }

    // Constructor with all fields
    public Person(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // ABSTRACTION: every Person must say what role it is. No body here.
    public abstract String getRole();

    // ---- Getters and Setters (ENCAPSULATION) ----
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
