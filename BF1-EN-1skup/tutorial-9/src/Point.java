// class that defines 2D point
public class Point {
    // DATA
    // fields/attributes
    // ACCESS MODIFIERS - determine how accessible field or method is to outside classes
    // public - accessible from anywhere in the program
    // private - accessible only from inside the class
    // (default) - no keyword; accessible from same package/folder
    // protected - accessible from same package/folder + subclasses

    // ENCAPSULATION - making fields private in order to controll access and modification
    private int x;
    private int y;
    String color;
    static int counter = 0; // counts how many Points are created
    // CONSTRUCTORS - special methods that have no return type and help us
    // create/initialiaze objects from that class
    // Method/Constructor OVERLOADING - having method with same name but accepting different arguments
    public Point(){
//        x = 0;
//        y = 0;
//        color = "black";
        this(0);
    }

//    public Point(int y){
//        this.y= y;
//        this.x = 0;
//        this.color = "black";
//    } // since we already have constructor that accepts one int we cant create another
    public Point(int x){
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
//        this(x,0,"black");
        this(x,0);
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
        drawPoint();
        counter++;
    }

    // ACTIONS/BEHAVIOR

    // method for drawing a point
    public void drawPoint(){
        System.out.println("Drawing " + color + " Point at (" + x + "," + y +")");
    }
    // static version of same method
    public static void drawPoint(Point p){
        System.out.println("Drawing " + p.color + " Point at (" + p.x + "," + p.y +")");
    }

    // OVERRIDING method - changing the behavior of inherited method from parent class
    @Override
    public String toString(){
        return "Point("+x+","+y+")";
    }

    // GETTERS - public methods that help us read a private field
    public int getX(){
        return x;
    }
    // SETTERS - public methods that help us write/modify a private field
    public void setX(int x){
        // check if x is negative
        if(x < 0) System.out.println(x + " is negative, we do not accept. Nothing was changed!");
        else this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        // check if y is negative
        if(y < 0) System.out.println(y + " is negative, we do not accept. Nothing was changed!");
        else this.y = y;
    }

    // SOME USEFUL METHODS FOR POINTS
    // distance from current point to some other point
    public double euclideanDist(Point other){
        double dX = other.x - this.x;
        double dY = other.y - this.y;

        return Math.sqrt((dX * dX) + (dY * dY));
    }

    // static version of this - distance between any 2 points
    public static double euclideanDist(Point p1, Point p2){
        double dX = p1.x - p2.x;
        double dY = p1.y - p2.y;

        return Math.sqrt((dX * dX) + (dY * dY));
    }

    // distance from current point to origin (0,0)
    public double distanceFromOrigin(){
        Point origin = new Point();
//        Point origin = new Point(0);
//        Point origin = new Point(0,0);
//        Point origin = new Point(0,0,"black");
        return euclideanDist(origin);
    }

    // create a new point as a midpoint between current point and some other point
    public Point midpoint(Point other){
        int midX = (this.x + other.x) / 2;
        int midY = (this.y + other.y) / 2;

        return new Point(midX, midY);
    }

    // calculate area of square defined by current point and some other point
    public double areaOfSquare(Point other){
        double diagonal = euclideanDist(other);
        return (diagonal * diagonal) / 2;
    }

    public double perimeterOfSquare(Point other){
        double diagonal = euclideanDist(other);
        double side = diagonal / Math.sqrt(2);
        return 4 * side;
    }
}
