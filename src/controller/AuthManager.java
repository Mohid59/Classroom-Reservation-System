package controller;

import database.DatabaseConnection;
import model.Admin;
import model.Person;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// Handles login. Talks to the "users" table.
public class AuthManager {

    // Tries to log in. Returns a Person (Admin or User) if correct, else null.
    // POLYMORPHISM: the return type is Person, but the real object is either
    // an Admin or a User depending on the role stored in the database.
    public Person login(String username, String password) {
        // SQL with ? placeholders to stay safe from SQL injection.
        String sql = "SELECT id, username, password, role FROM users WHERE username = ? AND password = ?";

        // try-with-resources closes the connection/statement/result automatically.
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password); // NOTE: plain-text password. A real app would HASH it.

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String dbUser = rs.getString("username");
                    String dbPass = rs.getString("password");
                    String role = rs.getString("role");

                    // Build the correct object based on the role column.
                    if ("ADMIN".equalsIgnoreCase(role)) {
                        return new Admin(id, dbUser, dbPass);
                    } else {
                        return new User(id, dbUser, dbPass);
                    }
                }
            }
        } catch (Exception e) {
            // Never crash: print the problem and return null (login failed).
            System.out.println("Login error: " + e.getMessage());
        }
        return null; // no matching user found
    }
}
