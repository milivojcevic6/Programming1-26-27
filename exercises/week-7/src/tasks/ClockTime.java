package tasks;

/*
 * Task 1: ClockTime Class
 * Naloga 1: Razred ClockTime
 *
 * Implement a 24-hour clock time with private hours (0-23) and minutes (0-59):
 * - Constructors:
 *     ClockTime()                         -> 00:00
 *     ClockTime(int hours)                -> hours:00
 *     ClockTime(int hours, int minutes)   -> if hours not in [0, 23] or minutes not in [0, 59],
 *                                            default the invalid field to 0
 * - Getters and setters (setHours/setMinutes ignore invalid out-of-range values)
 * - totalMinutes(): returns hours * 60 + minutes
 * - addMinutes(int mins): advances time by mins (>= 0), wrapping cleanly past 23:59
 * - isEarlierThan(ClockTime other): returns true if this time is strictly earlier than other
 * - toString(): returns "HH:MM" with leading zeros, e.g. "09:05"
 */
public class ClockTime {

    private int hours;
    private int minutes;

    public ClockTime() {
        // TODO
    }

    public ClockTime(int hours) {
        // TODO
    }

    public ClockTime(int hours, int minutes) {
        // TODO
    }

    public int getHours() {
        // TODO
        return 0;
    }

    public void setHours(int hours) {
        // TODO
    }

    public int getMinutes() {
        // TODO
        return 0;
    }

    public void setMinutes(int minutes) {
        // TODO
    }

    public int totalMinutes() {
        // TODO
        return 0;
    }

    public void addMinutes(int mins) {
        // TODO
    }

    public boolean isEarlierThan(ClockTime other) {
        // TODO
        return false;
    }

    @Override
    public String toString() {
        // TODO
        return "00:00";
    }
}
