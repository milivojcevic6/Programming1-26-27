public class Car {
    // Data
    private String brand;
    private String model;
    double price;
    int hp;
    boolean isTurnedOn = false;

    // methods

    public Car(String brand, int hp, double price, String model) {
        this.brand = brand;
        this.hp = hp;
        this.price = price;
        this.model = model;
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

    @Override
    public String toString() {
        return brand + " " + model + " |$" + price + " with "+ hp + " horse powers.";
    }

    public void turnOn(){
        isTurnedOn = true;
        System.out.println("Engine is running! BRMMMM");
    }
    public void turnOff(){
        isTurnedOn = false;
        System.out.println("Engine is stopped!");
    }

    public void playSong(String song){
        System.out.println("Radio is on and "+ song + " is playing!");
    }
}
