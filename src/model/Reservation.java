package model;

// A simple data class for one reservation.
// Dates and times are kept as Strings to keep the project simple.
public class Reservation {

    // ENCAPSULATION: all fields private with getters/setters.
    private int id;
    private int classroomId;
    private String reservedBy;
    private String reservationDate; // format: YYYY-MM-DD
    private String startTime;       // format: HH:MM:SS
    private String endTime;         // format: HH:MM:SS
    private String purpose;

    public Reservation() {
    }

    public Reservation(int id, int classroomId, String reservedBy, String reservationDate,
                       String startTime, String endTime, String purpose) {
        this.id = id;
        this.classroomId = classroomId;
        this.reservedBy = reservedBy;
        this.reservationDate = reservationDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.purpose = purpose;
    }

    // ---- Getters and Setters ----
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(int classroomId) {
        this.classroomId = classroomId;
    }

    public String getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(String reservedBy) {
        this.reservedBy = reservedBy;
    }

    public String getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(String reservationDate) {
        this.reservationDate = reservationDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    @Override
    public String toString() {
        return "Reservation #" + id + " on " + reservationDate
                + " (" + startTime + " - " + endTime + ")";
    }
}
