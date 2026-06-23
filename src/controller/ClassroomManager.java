package controller;

import database.DatabaseConnection;
import model.Classroom;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

// Handles all classroom database work (CRUD = Create, Read, Update, Delete).
public class ClassroomManager {

    // CREATE: add a new classroom. Returns true if it worked.
    public boolean addClassroom(Classroom c) {
        String sql = "INSERT INTO classrooms (room_name, building, capacity, has_projector) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getRoomName());
            ps.setString(2, c.getBuilding());
            ps.setInt(3, c.getCapacity());
            ps.setBoolean(4, c.isHasProjector());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("addClassroom error: " + e.getMessage());
            return false;
        }
    }

    // UPDATE: change an existing classroom (found by id).
    public boolean updateClassroom(Classroom c) {
        String sql = "UPDATE classrooms SET room_name = ?, building = ?, capacity = ?, has_projector = ? WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getRoomName());
            ps.setString(2, c.getBuilding());
            ps.setInt(3, c.getCapacity());
            ps.setBoolean(4, c.isHasProjector());
            ps.setInt(5, c.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateClassroom error: " + e.getMessage());
            return false;
        }
    }

    // DELETE: remove a classroom by id.
    public boolean deleteClassroom(int id) {
        String sql = "DELETE FROM classrooms WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("deleteClassroom error: " + e.getMessage());
            return false;
        }
    }

    // READ: get every classroom in a list.
    public List<Classroom> getAllClassrooms() {
        List<Classroom> list = new ArrayList<>();
        String sql = "SELECT * FROM classrooms ORDER BY id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rowToClassroom(rs));
            }
        } catch (Exception e) {
            System.out.println("getAllClassrooms error: " + e.getMessage());
        }
        return list;
    }

    // METHOD OVERLOADING #1: search classrooms by name (text "contains").
    public List<Classroom> searchClassroom(String name) {
        List<Classroom> list = new ArrayList<>();
        String sql = "SELECT * FROM classrooms WHERE room_name LIKE ? ORDER BY id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rowToClassroom(rs));
                }
            }
        } catch (Exception e) {
            System.out.println("searchClassroom(name) error: " + e.getMessage());
        }
        return list;
    }

    // METHOD OVERLOADING #2: search classrooms by minimum capacity.
    public List<Classroom> searchClassroom(int minCapacity) {
        List<Classroom> list = new ArrayList<>();
        String sql = "SELECT * FROM classrooms WHERE capacity >= ? ORDER BY id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, minCapacity);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rowToClassroom(rs));
                }
            }
        } catch (Exception e) {
            System.out.println("searchClassroom(minCapacity) error: " + e.getMessage());
        }
        return list;
    }

    // Helper: turn one database row into a Classroom object.
    private Classroom rowToClassroom(ResultSet rs) throws Exception {
        return new Classroom(
                rs.getInt("id"),
                rs.getString("room_name"),
                rs.getString("building"),
                rs.getInt("capacity"),
                rs.getBoolean("has_projector")
        );
    }
}
