// 2D point
public class Point {
    // DATA
    // fields/attributes
    // ENCAPSULATION - making fields private and controlling access and modification

    // ACCESS MODIFIERS
    // public - accessible from anywhere in the program
    // private - accessible only within the class
    // (default) - no keyword; accessible within package/folder
    // protected - accessible within package/folder + subclasses
    private int x;
    private int y;
    String color;
    static int counter = 0;

    // CONSTRUCTOR - special method that helps us create objects from given class
    // METHOD OVERLOADING - having same name for method and different parameters

    public Point(){
//        x = 0;
//        y = 0;
//        color = "black";
        this(0);
    }

//    public Point(int y){
//        this.y = y;
//        x = 0;
//        color = "black";
//    } // not allowed

    public Point(int x){
        // if y not provided set it to 0
//        this.x = x;
//        y = 0;
//        color = "black";
        this(x, 0);
    }

    public Point(int x, int y){
//        this.x = x;
//        this.y = y;
//        color = "black";
        this(x, y, "black");
    }

    public Point(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        drawPoint();
        counter++;
    }

    // METHODS
    // behavior of class/objects
    public void drawPoint(){
        System.out.println("Drawing " + color + " Point at ("+ x+ "," + y+")");
    }

    // static is missing
    public static void drawPoint(Point p){
        System.out.println("Drawing " + p.color + " Point at ("+ p.x+ "," + p.y+")");
    }

    // OVERRIDE a method - change the behavior of method inherited from parent class

    @Override
    public String toString(){
        return color + " Point at (" +  x + "," + y+")";
    }

    // GETTERS - helps us read private field
    public int getX(){
        return x;
    }
    // SETTERS
    public void setX(int x){
        // lets say we dont allow negative numbers for x
        if(x < 0) System.out.println(x + " is negative, and we dont allow that! Nothing will be changed!");
        else this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        // lets say we dont allow negative numbers for x
        if(y < 0) System.out.println(y + " is negative, and we dont allow that! Nothing will be changed!");
        else this.y = y;
    }

    // some useful methods for points
    // calculate distance from current point to another point
    public double euclideanDistance(Point other){
        double dX = other.x - this.x;
        double dY = other.y - this.y;
        return Math.sqrt((dX*dX) + (dY*dY));
    }

    public static double euclideanDistance(Point p1, Point p2){
        double dX = p2.x - p1.x;
        double dY = p2.y - p1.y;
        return Math.sqrt((dX*dX) + (dY*dY));
    }

    // calculate distance from point to origin (0,0)
    public double distanceFromOrigin(){
        Point origin = new Point();
//        Point origin = new Point(0);
//        Point origin = new Point(0,0);
//        Point origin = new Point(0,0,"black");
        return euclideanDistance(origin);
    }

    // method that creates new point as midpoint between 2 points
    public Point midpoint(Point other){
        int midX = (this.x + other.x) / 2;
        int midY = (this.y + other.y) / 2;
        return new Point(midX,midY);
    }

    // calculate area of square defined by 2 points
    public double areaOfSquare(Point other){
        double diagonal = euclideanDistance(other);
        return (diagonal * diagonal) / 2;
    }

    public double perimeterOfSquare(Point other){
        double diagonal = euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);
        return 4 * side;
    }
}
