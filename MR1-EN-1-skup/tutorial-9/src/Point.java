// Object that represents 2D point

public class Point {

    // DATA
    // fields/attributes
    // ACCESS MODIFIERS
    // public - accessible from anywhere in the program
    // private - accessible only from inside the class
    // (default) - no keyword; accessible from same package/folder
    // protected - accessible from same package/folder + subclasses

    // ENCAPSULATION - hiding fields from user and deciding how accessible
    // and modifiable we want them to be
    private int x;
    private int y;
    String color;
    static int counter = 0; // count how many points we created

    // CONSTRUCTORS - special method with no return value that helps
    // us create a new object of this class
    // CONSTRUCTOR/METHOD OVERLOADING - having same method that accepts
    // different number or type of parameters

    public Point(){
//        x = 0;
//        y = 0;
//        color = "black";
        this(0);
    }
//    public Point(int y){
//        // if y is missing set it to 0
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
//    } // not allowed bcs we already have Point(int); name of variable is ignored

    public Point(int x){
        // if y is missing set it to 0
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
//        this(x,0,"black");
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
        //drawYourself();
        counter++;
    }

    // BEHAVIOR/ACTIONS
    public void drawYourself(){
        System.out.println("Drawing "+color+" Point (" + x +"," + y + ")");
    }

    public static void drawPoint(Point p) {
        System.out.println("Drawing "+ p.color+" Point (" + p.x +"," + p.y + ")");
    }

    // OVERRIDING A METHOD - changing behavior of inherited parent class method
    @Override
    public String toString() {
        return color + " point at (" + x + ","+y +")";
    }
    // GETTERS - helps us read the data in private field (get the field)
    public int getX(){
        return x;
    }
    // SETTERS - helps us set the value of private field (set the field)
    public void setX(int x){
        // we dont allow negative x
        if(x < 0) System.out.println(x +" is negative, will be ignored!");
        else this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        // we dont allow negative y
        if(y < 0) System.out.println(y +" is negative, will be ignored!");
        else this.y = y;
    }

    // SOME USEFUL METHODS FOR POINTS
    public double euclideanDist(Point other){
        double dX = this.x - other.x;
        double dY = this.y - other.y;

        return Math.sqrt((dX * dX) + (dY * dY));
    }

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

    // create new point at midpoint between current point and some other point
    public Point midpoint(Point other){
        int midX = (this.x + other.x) / 2;
        int midY = (this.y + other.y) / 2;

        return new Point(midX,midY);
    }

    // calculate area of square defined by 2 points (this and some other point)
    public double areaOfSquare(Point other){
        double diagonal = euclideanDist(other);
        return (diagonal * diagonal) /2;
    }

    public double perimeterOfSquare(Point other){
        double diagonal = euclideanDist(other);
        double side = diagonal / Math.sqrt(2);

        return 4 * side;

    }


}
