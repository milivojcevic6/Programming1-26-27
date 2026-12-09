package solutions;

public class ClockTime {

    private int hours;
    private int minutes;

    public ClockTime() {
        this(0, 0);
    }

    public ClockTime(int hours) {
        this(hours, 0);
    }

    public ClockTime(int hours, int minutes) {
        this.hours = (hours >= 0 && hours < 24) ? hours : 0;
        this.minutes = (minutes >= 0 && minutes < 60) ? minutes : 0;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        if (hours >= 0 && hours < 24) {
            this.hours = hours;
        }
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        if (minutes >= 0 && minutes < 60) {
            this.minutes = minutes;
        }
    }

    public int totalMinutes() {
        return hours * 60 + minutes;
    }

    public void addMinutes(int mins) {
        if (mins < 0) {
            return;
        }
        int updated = (totalMinutes() + mins) % (24 * 60);
        this.hours = updated / 60;
        this.minutes = updated % 60;
    }

    public boolean isEarlierThan(ClockTime other) {
        return this.totalMinutes() < other.totalMinutes();
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours, minutes);
    }
}
