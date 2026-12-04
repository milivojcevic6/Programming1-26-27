public class Car {
    private String brand;
    private String model;
    private double price;
    static int counter = 0;
    public Car(double price, String model, String brand) {
        this.price = price;
        this.model = model;
        this.brand = brand;
        counter++;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        // dont allow negative price
        if(price >= 0) this.price = price;
    }

    // methods
    public void drive(){
        System.out.println(brand + " " + model + " is drving!");
    }

    public void playSong(String song){
        System.out.println("Radio is on, and " + song + " is playing!");
    }

    @Override
    public String toString(){
        return brand + " " + model + " with price of "+ price + "$";
    }
}
