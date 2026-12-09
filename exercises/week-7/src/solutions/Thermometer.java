package solutions;

public class Thermometer {

    private static final double ABSOLUTE_ZERO = -273.15;
    private double celsius;

    public Thermometer() {
        this(0.0);
    }

    public Thermometer(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius < ABSOLUTE_ZERO) {
            this.celsius = ABSOLUTE_ZERO;
        } else {
            this.celsius = celsius;
        }
    }

    public double getFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public void adjust(double delta) {
        setCelsius(this.celsius + delta);
    }

    public boolean isFreezing() {
        return celsius <= 0.0;
    }

    @Override
    public String toString() {
        return celsius + " C";
    }
}
