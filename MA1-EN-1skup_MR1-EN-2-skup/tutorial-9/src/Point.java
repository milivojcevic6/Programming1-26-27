public class Point {
    // 2D point
    // DATA
    // Fields/attributes - way to store data in the object
    // ENCAPSULATION - keeping fields private and allowing user to interact with them using public methods
    // ACCESS MODIFIERS
    // public - accessible from anywhere in the program
    // private - accessible only within same class
    // (default) - no keyword; accessible inside same package/folder
    // protected - same package + subclasses;
    private int x;
    private int y;
    String color;
    static int counter = 0;

    // CONSTRUCTORS - special methods that help us create a new object and set the fields on craetion
    // if y is not specified put 0 as value

    // METHOD OVERLOADING
    // CONSTRUCTOR OVERLOADING
    public Point(){
//        this.x = 0;
//        this.y = 0;
//        this.color = "black";
        this(0);
    }

    public Point(int x){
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
        this.x = x; // this - reference to the object itself
        this.y = y;
        this.color = color;
        counter++;
    }
    // BEHAVIOR/FUNCIONALITIES/ACTIONS


    public void drawPoint(){
        System.out.println("Drawing " + this);
    }

    public static void drawPoint(Point p){
//        System.out.println("Drawing " + p);
        p.drawPoint();
    }

    public static void printCounter(){
        System.out.println("Total points created: " + counter);
        //System.out.println(this.x); cant access non-static fields from static method
    }

    // OVERRIDE method toString() changing method behavior
    @Override
    public String toString() {
        return "Point("+x+","+y+")";
    }

    // GETTERS - let us read the value of certain field
    public int getX(){
        return x;
    }
    // SETTERS - let us set the value for a field
    public void setX(int x){
        // dont allow negative x
        if(x < 0) System.out.println("We dont allow negative numbers for x. Nothing was changed!");
        else {
            this.x = x;
            System.out.println("X is now "+ x);
        }
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        // dont allow negative x
        if(y < 0) System.out.println("We dont allow negative numbers for y. Nothing was changed!");
        else {
            this.y = y;
            System.out.println("Y is now "+ y);
        }
    }

    public double euclideanDist(Point other){
        double dX = other.x - this.x;
        double dY = other.y - this.y;

        return Math.sqrt((dX * dX) + (dY * dY));
    }

    public static double euclideanDist(Point start, Point end){
        return start.euclideanDist(end);
    }

    public Point midpoint(Point other){
        int midX = (this.x + other.x) / 2;
        int midY = (this.y + other.y) / 2;
        return new Point(midX, midY);
    }

    public double squareArea(Point other){
        double diagonal = euclideanDist(other);
        return (diagonal * diagonal) / 2;
    }

    public double squarePerimeter(Point other){
        double diagonal = euclideanDist(other);
        return (4 * diagonal) / Math.sqrt(2);
    }


}
