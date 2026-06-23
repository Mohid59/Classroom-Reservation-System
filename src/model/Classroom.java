package model;

// A simple data class for one classroom (Class & Object concept).
public class Classroom {

    // ENCAPSULATION: all fields private with getters/setters.
    private int id;
    private String roomName;
    private String building;
    private int capacity;
    private boolean hasProjector;

    public Classroom() {
    }

    public Classroom(int id, String roomName, String building, int capacity, boolean hasProjector) {
        this.id = id;
        this.roomName = roomName;
        this.building = building;
        this.capacity = capacity;
        this.hasProjector = hasProjector;
    }

    // ---- Getters and Setters ----
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isHasProjector() {
        return hasProjector;
    }

    public void setHasProjector(boolean hasProjector) {
        this.hasProjector = hasProjector;
    }

    // METHOD OVERRIDING: readable text, used in the classroom dropdown.
    @Override
    public String toString() {
        return roomName + " (" + building + ")";
    }
}
