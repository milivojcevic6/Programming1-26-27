public class Car {
    private String brand;
    private String model;
    private int year;
    double price;
    boolean isRunning;

    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public Car(String brand, String model, int year, double price, boolean isRunning) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.isRunning = isRunning;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    public boolean isRunning() {
        return isRunning;
    }


    public void setRunning(boolean running) {
        isRunning = running;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void turnOn(){
        isRunning = true;
        System.out.println("Engine is on. BRMMM");
    }

    public void playSong(String song){
        System.out.println("Radio is on and "+ song + " is playing!");
    }

    public String toString(){

        return brand + " " + model + " " + year + " $" + price + " is running: " + isRunning;
    }
}
