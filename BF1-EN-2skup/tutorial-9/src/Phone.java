public class Phone {
    // data
    // fields
    private String brand;
    private String model;
    private String color;
    double price;
    boolean isOn = false;

    // constructor


    public Phone(String brand, String model, String color, double price) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
    }

    // getters and setters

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

    public void turnOn(){
        isOn = true;
        System.out.println("Phone is on!");
    }
    public void turnOff(){
        isOn = false;
        System.out.println("Phone is off!");
    }

    @Override
    public String toString() {
        return "You just bought a new "+ color+ " " + brand + " " + model+ ". The price was $"+ price;
    }

    public void playSongOnSpotify(String song){
        System.out.println("Playing " + song + " on Spotify!");
    }
}
