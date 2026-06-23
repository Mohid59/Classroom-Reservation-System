package controller;

import database.DatabaseConnection;
import model.Reservation;
import utilities.Validator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

// Handles reservations: checking availability, booking, cancelling, history.
public class ReservationManager {

    // Returns true if the room is FREE for the given date/time (no clash).
    // DOUBLE BOOKING RULE: a clash exists when
    //   existing.start_time < new.end_time AND existing.end_time > new.start_time
    // on the same classroom and date. We COUNT clashes; free means count == 0.
    public boolean checkAvailability(int classroomId, String date, String startTime, String endTime) {
        String start = Validator.normalizeTime(startTime);
        String end = Validator.normalizeTime(endTime);

        String sql = "SELECT COUNT(*) FROM reservations "
                + "WHERE classroom_id = ? AND reservation_date = ? "
                + "AND start_time < ? AND end_time > ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, classroomId);
            ps.setString(2, date);
            ps.setString(3, end);   // existing.start_time < new.end_time
            ps.setString(4, start); // existing.end_time   > new.start_time

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 0; // free only if no clashing rows
                }
            }
        } catch (Exception e) {
            System.out.println("checkAvailability error: " + e.getMessage());
        }
        return false; // on error, treat as not available (safe choice)
    }

    // Creates a reservation, but only if the room is free.
    // Returns a clear message string for the GUI to show.
    public String createReservation(Reservation r) {
        String start = Validator.normalizeTime(r.getStartTime());
        String end = Validator.normalizeTime(r.getEndTime());

        // Must check availability FIRST and refuse if already booked.
        if (!checkAvailability(r.getClassroomId(), r.getReservationDate(), start, end)) {
            return "This room is already booked for that time. Please pick another slot.";
        }

        String sql = "INSERT INTO reservations "
                + "(classroom_id, reserved_by, reservation_date, start_time, end_time, purpose) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getClassroomId());
            ps.setString(2, r.getReservedBy());
            ps.setString(3, r.getReservationDate());
            ps.setString(4, start);
            ps.setString(5, end);
            ps.setString(6, r.getPurpose());

            if (ps.executeUpdate() > 0) {
                return "Reservation booked successfully!";
            }
            return "Could not save the reservation.";
        } catch (Exception e) {
            System.out.println("createReservation error: " + e.getMessage());
            return "Error while booking: " + e.getMessage();
        }
    }

    // Updates an existing reservation (found by id).
    public boolean updateReservation(Reservation r) {
        String start = Validator.normalizeTime(r.getStartTime());
        String end = Validator.normalizeTime(r.getEndTime());

        String sql = "UPDATE reservations SET classroom_id = ?, reserved_by = ?, "
                + "reservation_date = ?, start_time = ?, end_time = ?, purpose = ? WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getClassroomId());
            ps.setString(2, r.getReservedBy());
            ps.setString(3, r.getReservationDate());
            ps.setString(4, start);
            ps.setString(5, end);
            ps.setString(6, r.getPurpose());
            ps.setInt(7, r.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateReservation error: " + e.getMessage());
            return false;
        }
    }

    // Cancels (deletes) a reservation by id.
    public boolean cancelReservation(int id) {
        String sql = "DELETE FROM reservations WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("cancelReservation error: " + e.getMessage());
            return false;
        }
    }

    // Returns all reservations (the history list).
    public List<Reservation> getReservationHistory() {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT * FROM reservations ORDER BY reservation_date, start_time";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Reservation(
                        rs.getInt("id"),
                        rs.getInt("classroom_id"),
                        rs.getString("reserved_by"),
                        rs.getString("reservation_date"),
                        rs.getString("start_time"),
                        rs.getString("end_time"),
                        rs.getString("purpose")
                ));
            }
        } catch (Exception e) {
            System.out.println("getReservationHistory error: " + e.getMessage());
        }
        return list;
    }
}
