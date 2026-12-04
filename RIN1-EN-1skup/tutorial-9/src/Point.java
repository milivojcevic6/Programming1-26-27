public class Point {
    // point in 2D
    // DATA
    // FIELDS, ATTRIBUTES

    // public -> accessible from anywhere in the program
    // private -> ONLY accessible from inside the class
    // (default) -> no keyword accessible from inside the package/folder
    // protected -> same package + subclasses

    // ENCAPSULATION - protecting and controlling access to objects data
    private double x;
    private double y;
    private String color;
    static public int counter;

    // ACTIONS, BEHAVIOR
    // METHODS
    // Constructor - special type of method that
    // helps us create objects with different fields

    // OVERLOADING of constructor
    // empty constructor
    public Point(){
        this(0);
    }

    // we might want to allow creation of point without specifying colors
    public Point(double x) {
        this(x, 0);
    }
    // cant have 2 methods that accept same number and same types of parameters
//    public Point(double y) {
//        this(0, y);
//    }

    public Point(double x, double y){
//        this.x = x;
//        this.y = y;
//        // default color is black
//        this.color = "black";
        this(x, y, "black");
    }

    public Point(double x, double y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        counter++;
    }



    // OVERRIDING A METHOD - same name of a method; different bahavior
    @Override
    public String toString(){
        return color + " point with x = " + this.x + " and y = " + this.y;
    }

    public static void printCount(){
        System.out.println("Total points created: " + counter);
    }

    public static void hi(){
        System.out.println("Hello! I am a static method in Point class.");
    }

    // GETTERS and SETTERS
    // Getters allow reading the data fields
    // Setters allow writing to data fields
    public double getX(){
        return x;
    }

    public void setX(double x){
        // x must be non-negative
        if(x >= 0) this.x = x;
        else System.out.println("X must be non-negative!");
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        // y must be non-negative
        if(y >= 0) this.y = y;
        else System.out.println("Y must be non-negative!");
    }

    // Method that calculates distance from point a to point b
    // Euclidean distance
    // (x1,y1) (x2,y2)

    public double euclideanDistance(Point other){
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        double distance = Math.sqrt(Math.pow(dx,2) + Math.pow(dy,2)); //Math.pow(dy,2)
        return distance;
    }

    public double distanceFromOrigin(){
        // create a point at origin
        Point origin = new Point();
//        Point origin = new Point(0);
//        Point origin = new Point(0,0);
//        Point origin = new Point(0,0,"black");

        return euclideanDistance(origin);
    }

    public Point midpoint(Point other){
        double midX = (this.x + other.x) / 2;
        double midY = (this.y + other.y) / 2;
        return new Point(midX, midY);
    }

    public double squareArea(Point other){
        double diagonal = euclideanDistance(other);
        double area = (diagonal * diagonal) / 2;
        return area;
    }

    public double squarePerimeter(Point other){
        double diagonal = euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);
        double perimeter = 4 * side;
        return perimeter;
    }
}
