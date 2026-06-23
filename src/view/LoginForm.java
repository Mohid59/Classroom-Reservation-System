package view;

import controller.AuthManager;
import model.Person;
import utilities.Validator;

import javax.swing.*;
import java.awt.*;

// The first window: lets a user log in.
public class LoginForm extends JFrame {

    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);
    private final AuthManager authManager = new AuthManager();

    public LoginForm() {
        setTitle("Classroom Reservation System - Login");
        setSize(380, 220);
        setLocationRelativeTo(null);            // center on screen
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // A panel with a grid layout for the labels and fields.
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);

        JLabel title = new JLabel("Please log in");
        title.setFont(new Font("Arial", Font.BOLD, 16));

        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(title, g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 1;
        panel.add(new JLabel("Username:"), g);
        g.gridx = 1;
        panel.add(usernameField, g);

        g.gridx = 0; g.gridy = 2;
        panel.add(new JLabel("Password:"), g);
        g.gridx = 1;
        panel.add(passwordField, g);

        JButton loginButton = new JButton("Login");
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        panel.add(loginButton, g);

        add(panel);

        // When the button is clicked, try to log in.
        loginButton.addActionListener(e -> doLogin());
    }

    // Validates input, calls AuthManager, opens the dashboard if correct.
    private void doLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Input validation: both fields must be filled.
        if (!Validator.isNotEmpty(username) || !Validator.isNotEmpty(password)) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.");
            return;
        }

        // POLYMORPHISM: person is a Person, but really an Admin or User.
        Person person = authManager.login(username.trim(), password.trim());

        if (person == null) {
            JOptionPane.showMessageDialog(this, "Invalid username or password.");
            return;
        }

        // Login worked: open the dashboard and close this window.
        new DashboardForm(person).setVisible(true);
        dispose();
    }
}
