package controller;

import model.Reservation;

import java.util.List;

// Builds a simple text report of all reservations.
public class ReportManager {

    // REUSE: we use ReservationManager instead of writing SQL again.
    private final ReservationManager reservationManager = new ReservationManager();

    // Returns a String summary of every reservation.
    public String generateReport() {
        List<Reservation> all = reservationManager.getReservationHistory();

        StringBuilder sb = new StringBuilder();
        sb.append("=== RESERVATION REPORT ===\n");
        sb.append("Total reservations: ").append(all.size()).append("\n");
        sb.append("--------------------------------\n");

        if (all.isEmpty()) {
            sb.append("No reservations found.\n");
        } else {
            for (Reservation r : all) {
                sb.append("ID: ").append(r.getId())
                        .append(" | Room ID: ").append(r.getClassroomId())
                        .append(" | By: ").append(r.getReservedBy())
                        .append(" | Date: ").append(r.getReservationDate())
                        .append(" | Time: ").append(r.getStartTime())
                        .append(" - ").append(r.getEndTime())
                        .append(" | Purpose: ").append(r.getPurpose())
                        .append("\n");
            }
        }
        sb.append("--------------------------------\n");
        return sb.toString();
    }
}
