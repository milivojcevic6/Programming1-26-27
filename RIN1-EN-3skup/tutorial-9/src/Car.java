public class Car {
    // FIELDS
    private String brand;
    private String model;
    private int year;
    private double price;
    private boolean isRunning = false;

    // Constructor

    public Car(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    // setters and getters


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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }

    @Override
    public String toString() {
        return brand + " " + model + " " +year + " |$" + price + " is running? "+ isRunning;
    }

    public void turnOn(){
        isRunning = true;
        System.out.println("Engine is running! BRRMM");
    }

    public void turnOff(){
        isRunning = false;
        System.out.println("Engine stopped! :(");
    }


    public void playSong(String song){
        System.out.println("Radio is on and " + song + " is playing!");
    }


}
