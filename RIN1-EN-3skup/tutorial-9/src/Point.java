public class Point {
    // point in 2D

    // Access modifiers:
    // private - accessible only in same class
    // public - accessible anywhere in the program
    // (default) - no keyword; accessible inside same package/folder
    // protected - same package + subclasses

    // DATA
    // Fields/Attribures

    // Encapsulation - making fields private and deciding how users can access it
    private int x;
    private int y;
    private String color;
    static int counter = 0;

    // CONSTRUCTORS - special methods that allows us to create objects from this class
    // Method overloading (same method with different parameters)

    public Point(){
//        x = 0;
//        y = 0;
//        color = "black";
        this(0);
    }

    public Point(int x){
//        this.x = x;
//        this.y = 0;
//        this.color = "black";
        this(x,0);
    }
    // not allowed to have same number of arguments of same type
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

    public Point(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        drawPoint();
        counter++;
    }


    // BEHAVIOR/ACTIONS
    // Methods

    // OVERRIDING a method
    // change the behavior of existing/predefined method
    @Override
    public String toString(){
        return "Point(" + x + "," + y+")";
    }

    public void drawPoint(){
        System.out.println("Drawing " + this);
    }

    public static void drawPoint(Point p){
        p.drawPoint();
    }

    // static method cant access non-static fields
    public static void printCount(){
        System.out.println("Total points created: " + counter);
    }
    // GETTERS are used for reading the data
    public int getX(){
        return x;
    }

    // SETTERS are used to write to data (modify it)
    public void setX(int x){
        // decide on some rules for modification
        // we dont allow negative x
        if(x < 0) System.out.println(x + " is negative! Not allowed!");
        else {
            System.out.println("x changed to " + x);
            this.x = x;
        }
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        if(y < 0) System.out.println(y + " is negative! Not allowed!");
        else {
            System.out.println("y changed to " + y);
            this.y = y;
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Euclidean distance mehtod
    public double euclideanDistance(Point other){
        int dX = this.x - other.x;
        int dY = this.y - other.y;
        return Math.sqrt((dX * dX) + (dY * dY));
    }

    public static double euclideanDistance(Point p1, Point p2){
        return p1.euclideanDistance(p2);
    }

    public double distanceFromOrigin(){
        // origin is 0,0
        return euclideanDistance(new Point());
        // new Point(0)
        // new Point(0,0)
        // new Point(0,0,"black")
    }

    // create a point as midpoint between 2 points
    public Point midpoint(Point other){
        int midX = (this.x + other.x)/2;
        int midY = (this.y + other.y)/2;

        return new Point(midX,midY);
    }

    // calculate area of square defined by 2 points
    public double squareArea(Point other){
        double diagonal = euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);

        return side * side;
    }
    public double squarePerimeter(Point other){
        double diagonal = euclideanDistance(other);
        double side = diagonal / Math.sqrt(2);

        return side * 4;
    }



}
