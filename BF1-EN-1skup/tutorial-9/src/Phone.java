public class Phone {
    // fields
    private String brand;
    private String model;
    private String color;
    double price;
    boolean isOn = false;
    int storage;

    // contructor

    public Phone(String brand, String model, String color, double price, int storage) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.storage = storage;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // few methods
    public void turnOn(){
        isOn = true;
        System.out.println("Phone is on now!");
    }

    public void turnOff(){
        isOn = false;
        System.out.println("Phone is off now!");
    }

    public void playSongOnSpotify(String song){
        System.out.println("Playing " + song + " on Spotify!");
    }

    @Override
    public String toString() {
        return "You bought "+ color
                + " "+ brand +
                " " + model +
                " " + storage +
                "GB for $" + price + ".";
    }
}
