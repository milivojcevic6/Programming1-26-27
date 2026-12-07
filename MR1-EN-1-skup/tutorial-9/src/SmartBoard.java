public class SmartBoard {
    // data
    private String model;
    String color;
    double price;
    private double size;
    private int year;
    boolean isClean = true;

    // constructor

    public SmartBoard(String model, String color, double price, double size, int year) {
        this.model = model;
        this.color = color;
        this.price = price;
        this.size = size;
        this.year = year;
    }

    // setters and getters

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // toString

    @Override
    public String toString() {
        return color +
                " smart board "+ model+
                " from " + year +
                " with price $" + price +
                " and size: " + size + " squared cm.";
    }

    public void writeOnBoard(String text){
        isClean = false;
        System.out.println("Current text: " + text);
    }

    public void playSong(String song){
        System.out.println("Radio was turned on and song " + song + " started playing!");
    }

    public void cleanBoard(){
        isClean = true;
        System.out.println("Board is clean!");
    }
}
