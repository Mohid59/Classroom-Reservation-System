package view;

import controller.ClassroomManager;
import model.Classroom;
import utilities.Validator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// Panel for managing classrooms (Add / Update / Delete / Search / Show All).
public class ClassroomPanel extends JPanel {

    private final ClassroomManager manager = new ClassroomManager();

    // Form fields
    private final JTextField idField = new JTextField(5);       // hidden helper (read-only)
    private final JTextField nameField = new JTextField(12);
    private final JTextField buildingField = new JTextField(12);
    private final JTextField capacityField = new JTextField(6);
    private final JCheckBox projectorBox = new JCheckBox("Has Projector");
    private final JTextField searchField = new JTextField(12);

    // Table to show classrooms
    private final DefaultTableModel tableModel =
            new DefaultTableModel(new String[]{"ID", "Room", "Building", "Capacity", "Projector"}, 0);
    private final JTable table = new JTable(tableModel);

    public ClassroomPanel() {
        setLayout(new BorderLayout(10, 10));

        // ---- Form area (top) ----
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idField.setEditable(false);
        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Room:"));
        form.add(nameField);
        form.add(new JLabel("Building:"));
        form.add(buildingField);
        form.add(new JLabel("Capacity:"));
        form.add(capacityField);
        form.add(projectorBox);
        add(form, BorderLayout.NORTH);

        // ---- Table (center) ----
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---- Buttons (bottom) ----
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton showAllBtn = new JButton("Show All");
        JButton searchNameBtn = new JButton("Search by Name");
        JButton searchCapBtn = new JButton("Search by Min Capacity");
        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);
        buttons.add(showAllBtn);
        buttons.add(new JLabel("  Search:"));
        buttons.add(searchField);
        buttons.add(searchNameBtn);
        buttons.add(searchCapBtn);
        add(buttons, BorderLayout.SOUTH);

        // ---- Actions ----
        addBtn.addActionListener(e -> addClassroom());
        updateBtn.addActionListener(e -> updateClassroom());
        deleteBtn.addActionListener(e -> deleteClassroom());
        showAllBtn.addActionListener(e -> loadAll());
        searchNameBtn.addActionListener(e -> searchByName());
        searchCapBtn.addActionListener(e -> searchByCapacity());

        // Click a table row to copy it into the form for editing.
        table.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());

        loadAll(); // show data when the panel opens
    }

    // Fill the table from a list of classrooms.
    private void showInTable(List<Classroom> list) {
        tableModel.setRowCount(0); // clear old rows
        for (Classroom c : list) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getRoomName(), c.getBuilding(),
                    c.getCapacity(), c.isHasProjector() ? "Yes" : "No"
            });
        }
    }

    private void loadAll() {
        showInTable(manager.getAllClassrooms());
        clearForm();
    }

    // Reads the form, checks input, and returns a Classroom (or null if bad).
    private Classroom readForm() {
        if (!Validator.isNotEmpty(nameField.getText()) || !Validator.isNotEmpty(buildingField.getText())) {
            JOptionPane.showMessageDialog(this, "Room and Building cannot be empty.");
            return null;
        }
        if (!Validator.isValidNumber(capacityField.getText())) {
            JOptionPane.showMessageDialog(this, "Capacity must be a number.");
            return null;
        }
        Classroom c = new Classroom();
        c.setRoomName(nameField.getText().trim());
        c.setBuilding(buildingField.getText().trim());
        c.setCapacity(Integer.parseInt(capacityField.getText().trim()));
        c.setHasProjector(projectorBox.isSelected());
        return c;
    }

    private void addClassroom() {
        Classroom c = readForm();
        if (c == null) return;
        if (manager.addClassroom(c)) {
            JOptionPane.showMessageDialog(this, "Classroom added.");
            loadAll();
        } else {
            JOptionPane.showMessageDialog(this, "Could not add classroom.");
        }
    }

    private void updateClassroom() {
        if (!Validator.isValidNumber(idField.getText())) {
            JOptionPane.showMessageDialog(this, "Select a row from the table first.");
            return;
        }
        Classroom c = readForm();
        if (c == null) return;
        c.setId(Integer.parseInt(idField.getText().trim()));
        if (manager.updateClassroom(c)) {
            JOptionPane.showMessageDialog(this, "Classroom updated.");
            loadAll();
        } else {
            JOptionPane.showMessageDialog(this, "Could not update classroom.");
        }
    }

    private void deleteClassroom() {
        if (!Validator.isValidNumber(idField.getText())) {
            JOptionPane.showMessageDialog(this, "Select a row from the table first.");
            return;
        }
        int id = Integer.parseInt(idField.getText().trim());
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this classroom?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (manager.deleteClassroom(id)) {
                JOptionPane.showMessageDialog(this, "Classroom deleted.");
                loadAll();
            } else {
                JOptionPane.showMessageDialog(this, "Could not delete classroom.");
            }
        }
    }

    // Uses the OVERLOADED searchClassroom(String).
    private void searchByName() {
        if (!Validator.isNotEmpty(searchField.getText())) {
            JOptionPane.showMessageDialog(this, "Type a name to search.");
            return;
        }
        showInTable(manager.searchClassroom(searchField.getText().trim()));
    }

    // Uses the OVERLOADED searchClassroom(int).
    private void searchByCapacity() {
        if (!Validator.isValidNumber(searchField.getText())) {
            JOptionPane.showMessageDialog(this, "Type a number (min capacity) to search.");
            return;
        }
        showInTable(manager.searchClassroom(Integer.parseInt(searchField.getText().trim())));
    }

    // Copy the selected table row into the form fields.
    private void fillFormFromTable() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        idField.setText(tableModel.getValueAt(row, 0).toString());
        nameField.setText(tableModel.getValueAt(row, 1).toString());
        buildingField.setText(tableModel.getValueAt(row, 2).toString());
        capacityField.setText(tableModel.getValueAt(row, 3).toString());
        projectorBox.setSelected("Yes".equals(tableModel.getValueAt(row, 4).toString()));
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        buildingField.setText("");
        capacityField.setText("");
        projectorBox.setSelected(false);
    }
}
