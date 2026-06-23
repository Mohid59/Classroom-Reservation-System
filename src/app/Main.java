package app;

import view.LoginForm;

import javax.swing.*;

// The starting point of the whole program.
public class Main {

    public static void main(String[] args) {
        // Swing GUIs should be built on the Event Dispatch Thread (EDT).
        // SwingUtilities.invokeLater makes sure of that.
        SwingUtilities.invokeLater(() -> {
            LoginForm loginForm = new LoginForm();
            loginForm.setVisible(true);
        });
    }
}
