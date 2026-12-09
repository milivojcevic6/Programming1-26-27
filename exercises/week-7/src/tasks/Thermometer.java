package tasks;

/*
 * Task 2: Thermometer Class
 * Naloga 2: Razred Thermometer
 *
 * Implement a Thermometer storing temperature in Celsius (private double celsius):
 * - Constructors:
 *     Thermometer()               -> sets celsius to 0.0
 *     Thermometer(double celsius) -> if celsius < -273.15, clamp to -273.15
 * - getCelsius(), setCelsius(double c) (clamp to -273.15 if below absolute zero)
 * - getFahrenheit(): returns celsius * 9.0 / 5.0 + 32.0
 * - adjust(double delta): adds delta to celsius (clamping at -273.15 if needed)
 * - isFreezing(): returns true if celsius <= 0.0
 * - toString(): returns "<celsius> C" e.g. "20.0 C"
 */
public class Thermometer {

    private double celsius;

    public Thermometer() {
        // TODO
    }

    public Thermometer(double celsius) {
        // TODO
    }

    public double getCelsius() {
        // TODO
        return 0;
    }

    public void setCelsius(double celsius) {
        // TODO
    }

    public double getFahrenheit() {
        // TODO
        return 0;
    }

    public void adjust(double delta) {
        // TODO
    }

    public boolean isFreezing() {
        // TODO
        return false;
    }

    @Override
    public String toString() {
        // TODO
        return "0.0 C";
    }
}
