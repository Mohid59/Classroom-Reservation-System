package utilities;

// Small helper class with static methods to check user input.
public class Validator {

    // True if the text is not null and not empty (after trimming spaces).
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    // METHOD OVERLOADING #1: check that a String is a whole number.
    public static boolean isValidNumber(String text) {
        if (!isNotEmpty(text)) {
            return false;
        }
        try {
            Integer.parseInt(text.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // METHOD OVERLOADING #2: check that an int is inside a range (min..max).
    public static boolean isValidNumber(int value, int min, int max) {
        return value >= min && value <= max;
    }

    // True if the date looks like YYYY-MM-DD (simple length + split check).
    public static boolean isValidDate(String date) {
        if (!isNotEmpty(date)) {
            return false;
        }
        String[] parts = date.trim().split("-");
        if (parts.length != 3) {
            return false;
        }
        return isValidNumber(parts[0]) && isValidNumber(parts[1]) && isValidNumber(parts[2]);
    }

    // True if the time looks like HH:MM or HH:MM:SS.
    public static boolean isValidTime(String time) {
        if (!isNotEmpty(time)) {
            return false;
        }
        String[] parts = time.trim().split(":");
        if (parts.length != 2 && parts.length != 3) {
            return false;
        }
        for (String part : parts) {
            if (!isValidNumber(part)) {
                return false;
            }
        }
        return true;
    }

    // Turns "09:00" into "09:00:00" so MySQL TIME columns are happy.
    public static String normalizeTime(String time) {
        if (time == null) {
            return null;
        }
        String t = time.trim();
        String[] parts = t.split(":");
        if (parts.length == 2) {
            // add seconds
            return t + ":00";
        }
        // already HH:MM:SS (or something else we leave alone)
        return t;
    }
}
