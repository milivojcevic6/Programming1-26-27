public class Point {
    // 2D point in space

    // DATA
    // Fields, attributes

    // public - accessible to anywhere in the program
    // private - accessible only within the class
    // (default) - no keyword; accessible inside the same package/folder
    // protected - same package + subclasses

    // ENCAPSULATION - protects data and allows us to decide weather data should be modifiable, readable...

    private int x;
    private int y;
    String color;
    static int counter = 0;

    // CONSTRUCTORS
    // OVERLOADING
    // Constructor overloading
    public Point(){
//        this.x = 0;
//        this.y = 0;
//        this.color = "black";
        this(0); // chaining constructors
    }

    public Point(int x){
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
        this(x, 0);
    }
        // we cant create 2 methods that accept same number and same type of parameters
//    public Point(int y){
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
//    }

    public Point(int x, int y){
//        this.x = x;
//        this.y = y;
//        this.color = "black";
        this(x,y,"black");
    }

    // special method that allows us to create objects of that class
    public Point(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        //drawPoint();
        counter++;
    }

    // BEHAVIOR, ACTIONS
    @Override
    public String toString(){
       return "Point(" +x+ "," +y+ ") of color " + color;
    }

    public void drawPoint(){
        System.out.println("Drawing a point at (" +x+ "," +y+ ")");
    }

    public static void hi(){
        System.out.println("Hi, I am a static method from class Point.");
        System.out.println("Total points created: " + counter);
    }

    // SETTERS and GETTERS
    // GETTERS allow reading the data fields
    // SETTERS allow writing to data field (modifying it)
    public int getX(){
        return x;
    }

    public void setX(int x){
        // we allow only non-negative x
        if(x >= 0) this.x = x;
        else System.out.println("X must be non-negative! Nothing was changed!");
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        if(y >= 0) this.y = y;
        else System.out.println("Y must be non-negative! Nothing was changed!");
    }

    // distance between 2 points in 2D space
    public double euclideanDistance(Point other){
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt((dx * dx) + Math.pow(dy,2));
    }
    public static double euclideanDistance(Point a, Point b){
        return a.euclideanDistance(b);
    }

    public double distanceFromOrigin(){
        Point origin = new Point();
//        Point origin = new Point(0);
//        Point origin = new Point(0,0);
//        Point origin = new Point(0,0,"black");
        return euclideanDistance(origin);
//        return origin.euclideanDistance(this);
    }

    public Point midpoint(Point other){
        int midX = (this.x + other.x) / 2; // we dont care about integer division :P
        int midY = (this.y + other.y) / 2;

        return new Point(midX,midY);
    }

    public double squareArea(Point other){
        double diagonal =euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);
        return side * side;
    }

    public double squarePerimeter(Point other){
        double diagonal =euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);
        return 4 * side;
    }
}
