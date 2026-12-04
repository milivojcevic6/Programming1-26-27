public class Car {
    // data - fields
    private double speed;
    private String brand;
    private String model;
    boolean isRunning = false;
    double price;
    private int year;

    public Car(String brand, String model, double price, int year) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.year = year;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return brand + " " + model + " " + year + " |$"+price + " is on? " + isRunning;
    }

    public void turnOn(){
        System.out.println("engine is on. BRMMMM");
        this.isRunning = true;
    }

    public void turnOff(){
        System.out.println("engine is off.");
        this.isRunning = false;
    }

    public void playSong(String song){
        System.out.println("Radio is on, "+song + " is playing...");
    }

}
