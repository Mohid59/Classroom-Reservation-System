package view;

import controller.ClassroomManager;
import controller.ReservationManager;
import model.Classroom;
import model.Person;
import model.Reservation;
import utilities.Validator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// Panel for booking, checking, and cancelling reservations.
public class ReservationPanel extends JPanel {

    private final ReservationManager resManager = new ReservationManager();
    private final ClassroomManager classManager = new ClassroomManager();
    private final Person currentUser; // who is booking

    // Form fields
    private final JComboBox<Classroom> roomBox = new JComboBox<>();
    private final JTextField dateField = new JTextField(10);  // YYYY-MM-DD
    private final JTextField startField = new JTextField(6);  // HH:MM
    private final JTextField endField = new JTextField(6);    // HH:MM
    private final JTextField purposeField = new JTextField(15);
    private final JTextField idField = new JTextField(5);     // selected reservation id

    // Table of reservations
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Room ID", "By", "Date", "Start", "End", "Purpose"}, 0);
    private final JTable table = new JTable(tableModel);

    public ReservationPanel(Person currentUser) {
        this.currentUser = currentUser;
        setLayout(new BorderLayout(10, 10));

        // ---- Form (top) ----
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idField.setEditable(false);
        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Room:"));
        form.add(roomBox);
        form.add(new JLabel("Date (YYYY-MM-DD):"));
        form.add(dateField);
        form.add(new JLabel("Start (HH:MM):"));
        form.add(startField);
        form.add(new JLabel("End (HH:MM):"));
        form.add(endField);
        form.add(new JLabel("Purpose:"));
        form.add(purposeField);
        add(form, BorderLayout.NORTH);

        // ---- Table (center) ----
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---- Buttons (bottom) ----
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton checkBtn = new JButton("Check Availability");
        JButton bookBtn = new JButton("Book");
        JButton cancelBtn = new JButton("Cancel");
        JButton refreshBtn = new JButton("Show All");
        buttons.add(checkBtn);
        buttons.add(bookBtn);
        buttons.add(cancelBtn);
        buttons.add(refreshBtn);
        add(buttons, BorderLayout.SOUTH);

        // ---- Actions ----
        checkBtn.addActionListener(e -> checkAvailability());
        bookBtn.addActionListener(e -> book());
        cancelBtn.addActionListener(e -> cancel());
        refreshBtn.addActionListener(e -> loadAll());
        table.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());

        loadRooms();
        loadAll();
    }

    // Load classrooms into the dropdown.
    private void loadRooms() {
        roomBox.removeAllItems();
        for (Classroom c : classManager.getAllClassrooms()) {
            roomBox.addItem(c); // Classroom.toString() decides the label
        }
    }

    // Load all reservations into the table.
    private void loadAll() {
        tableModel.setRowCount(0);
        List<Reservation> list = resManager.getReservationHistory();
        for (Reservation r : list) {
            tableModel.addRow(new Object[]{
                    r.getId(), r.getClassroomId(), r.getReservedBy(),
                    r.getReservationDate(), r.getStartTime(), r.getEndTime(), r.getPurpose()
            });
        }
        idField.setText("");
    }

    // Validates the date/time fields. Returns true if all good.
    private boolean validateTimeFields() {
        if (roomBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please add/select a classroom first.");
            return false;
        }
        if (!Validator.isValidDate(dateField.getText())) {
            JOptionPane.showMessageDialog(this, "Date must look like YYYY-MM-DD.");
            return false;
        }
        if (!Validator.isValidTime(startField.getText()) || !Validator.isValidTime(endField.getText())) {
            JOptionPane.showMessageDialog(this, "Start/End time must look like HH:MM.");
            return false;
        }
        return true;
    }

    private void checkAvailability() {
        if (!validateTimeFields()) return;
        Classroom room = (Classroom) roomBox.getSelectedItem();
        boolean free = resManager.checkAvailability(
                room.getId(), dateField.getText().trim(),
                startField.getText().trim(), endField.getText().trim());
        if (free) {
            JOptionPane.showMessageDialog(this, "Room is AVAILABLE for that time.");
        } else {
            JOptionPane.showMessageDialog(this, "Room is NOT available (already booked).");
        }
    }

    private void book() {
        if (!validateTimeFields()) return;
        if (!Validator.isNotEmpty(purposeField.getText())) {
            JOptionPane.showMessageDialog(this, "Purpose cannot be empty.");
            return;
        }
        Classroom room = (Classroom) roomBox.getSelectedItem();

        Reservation r = new Reservation();
        r.setClassroomId(room.getId());
        r.setReservedBy(currentUser.getUsername());
        r.setReservationDate(dateField.getText().trim());
        r.setStartTime(startField.getText().trim());
        r.setEndTime(endField.getText().trim());
        r.setPurpose(purposeField.getText().trim());

        // createReservation blocks double booking and returns a message.
        String message = resManager.createReservation(r);
        JOptionPane.showMessageDialog(this, message);
        loadAll();
    }

    private void cancel() {
        if (!Validator.isValidNumber(idField.getText())) {
            JOptionPane.showMessageDialog(this, "Select a reservation row to cancel.");
            return;
        }
        int id = Integer.parseInt(idField.getText().trim());
        int confirm = JOptionPane.showConfirmDialog(this, "Cancel this reservation?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (resManager.cancelReservation(id)) {
                JOptionPane.showMessageDialog(this, "Reservation cancelled.");
                loadAll();
            } else {
                JOptionPane.showMessageDialog(this, "Could not cancel reservation.");
            }
        }
    }

    // Copy the selected reservation row into the form.
    private void fillFormFromTable() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        idField.setText(tableModel.getValueAt(row, 0).toString());
        dateField.setText(tableModel.getValueAt(row, 3).toString());
        startField.setText(tableModel.getValueAt(row, 4).toString());
        endField.setText(tableModel.getValueAt(row, 5).toString());
        purposeField.setText(tableModel.getValueAt(row, 6).toString());
    }
}
