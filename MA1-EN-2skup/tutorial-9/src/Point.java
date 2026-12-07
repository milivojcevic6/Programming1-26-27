// 2D point
public class Point {
    // DATA
    // fields/attributes

    // ACCESS MODIFIERS
    // public - accessible from anywhere in the program
    // private - accessible only from same class
    // (default) - no keyword; accessible only inside same package/folder
    // protected - same package/folder + subclasses

    // ENCAPSULATION - Making data private to make it more secure and less prone to errors
    private int x;
    private int y;
    String color;
    // count how many objects we created of this class
    static int counter = 0;

    // CONSTRUCTORS - methods that help us create a new object from this class
    // Constructor/method overloading - having methods that have same name, but different parameters

    public Point(){
        // if no arguments create point at origin(0,0)
//        this.x = 0;
//        this.y = 0;
//        this.color = "black";
        this(0);
    }
//    public Point(int y){ // not allowed bcs Point(int) already exists (name is ignored)
//        // if only x is provided set y to 0
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
//    }

    public Point(int x){
        // if only x is provided set y to 0
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
        this(x, 0);
    }

    public Point(int x, int y){
//        this.x = x;
//        this.y = y;
//        this.color = "black";
        this(x,y,"black");
    }

    public Point(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        System.out.println("Point created...");
        drawPoint();

        // increment counter each time new object is created
        counter++;
    }

    // BEHAVIOR/ACTIONS
    // methods
    // again overloading of a method
    public void drawPoint(){
        System.out.println("Point("+ x + "," + y + ")");
    }

    public static void drawPoint(Point p){
        System.out.println("Point("+ p.x + "," + p.y + ")");
    }

    // METHOD OVERRIDING - changing behavior of the method inherited from parent class


    @Override
    public String toString() {
        return "Point (" + x + "," + y + ")";
    }

    // GETTERS AND SETTERS
    // GETTERS - allow user to read the data

    public int getX() {
        return x;
    }

    public int getY(){
        return y;
    }

    // SETTERS - allow user to write to data/ to modify it
    public void setX(int x){
        // we dont allow x to be negative
        if(x < 0) System.out.println("Negaive x is not allowed! Nothing was changed!");
        else this.x = x;
    }

    public void setY(int y){
        this.x = x;
    }

    // some useful methods
    public double euclideanDistance(Point other){
        double dX = other.x - this.x;
        double dY = other.y - this.y;
        return Math.sqrt((dX * dX) + (dY*dY));
    }

    public static double euclideanDistance(Point p1, Point p2){
        double dX = p2.x - p1.x;
        double dY = p2.y - p1.y;
        return Math.sqrt((dX * dX) + (dY*dY));
    }

    // distance from origin
    public double distanceFromOrigin(){
        Point origin = new Point();
//        Point origin = new Point(0);
//        Point origin = new Point(0,0);
//        Point origin = new Point(0,0,"black");

        return euclideanDistance(origin);
    }

    // create point in the middle of 2 points
    public Point midpoint(Point other){
        int midX = (other.x + this.x) / 2;
        int midY = (other.y + this.y) / 2;

        return new Point(midX, midY);
    }

    // calculate area of square defined by 2 points

    public double areaOfSquare(Point other){
        double diagonal = euclideanDistance(other);
        return (diagonal * diagonal) / 2;
    }

    public double perimeterOfSquare(Point other){
        double diagonal = euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);
        return side * 4;
    }

    public void dot(){
        System.out.print(" ("+x+","+y+") ");
    }

}
