package view;

import controller.ReportManager;
import model.Person;

import javax.swing.*;
import java.awt.*;

// The main window after login. Holds the two panels in tabs.
public class DashboardForm extends JFrame {

    private final Person currentUser; // POLYMORPHISM: Admin or User
    private final ReportManager reportManager = new ReportManager();

    public DashboardForm(Person currentUser) {
        this.currentUser = currentUser;

        setTitle("Classroom Reservation System - Dashboard");
        setSize(820, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Top bar: shows who is logged in ---
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        // getRole() differs for Admin vs User = polymorphism in action.
        JLabel welcome = new JLabel("Logged in as: " + currentUser.getUsername()
                + "  (" + currentUser.getRole() + ")");
        welcome.setFont(new Font("Arial", Font.BOLD, 14));
        top.add(welcome);
        add(top, BorderLayout.NORTH);

        // --- Center: tabbed panes for classrooms and reservations ---
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Classrooms", new ClassroomPanel());
        tabs.addTab("Reservations", new ReservationPanel(currentUser));
        add(tabs, BorderLayout.CENTER);

        // --- Bottom bar: report + logout buttons ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton reportButton = new JButton("Generate Report");
        JButton logoutButton = new JButton("Logout");
        bottom.add(reportButton);
        bottom.add(logoutButton);
        add(bottom, BorderLayout.SOUTH);

        // Show the report text in a scrollable popup.
        reportButton.addActionListener(e -> showReport());

        // Logout: go back to the login window.
        logoutButton.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });
    }

    private void showReport() {
        String report = reportManager.generateReport();
        JTextArea area = new JTextArea(report, 20, 50);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Reservation Report", JOptionPane.INFORMATION_MESSAGE);
    }
}
