import java.util.Arrays;

public class Main {
    static void main(String[] args) {
//        Point p1 = new Point(1,3,"blue");
//        Point.hi();
//        //System.out.println(p1.x);
//        System.out.println(p1.getX());
//        //System.out.println(p1.y);
//        Point p2 = new Point(8,4,"red");
////        p2.x = -23;
////        p2.setX(-23);
////        p2.setX(220);
////        p2.setY(-23);
////        p2.setY(23);
//        //p2.y = -9;
////        System.out.println(p2.x);
////        System.out.println(p2.y);
////        System.out.println(p1.x);
////        System.out.println(p1.y);
//        Point p3 = new Point(2,54);
//        Point p4 = new Point(22);
//        Point p5 = new Point();
//
//        System.out.println(p1);
//        System.out.println(p2);
//        System.out.println(p3);
//        System.out.println(p4);
//
//        // calling a non-static method - we need an object to call it
//        p1.drawPoint();
//        // calling static method
//        Point.hi();
////        System.out.println(p1.counter);
////        System.out.println(p3.counter);
//
//        System.out.println("Distance from " + p1 + " and " + p2 + ": " + p1.euclideanDistance(p2));
//        System.out.println("Distance from " + p1 + " and " + p2 + ": " + Point.euclideanDistance(p1, p2));
//        System.out.println("Distance from " + p1 + " and origin: " + p1.distanceFromOrigin());
//        Point.hi();
//
//        Point midPoint = p1.midpoint(p2);
//        System.out.println(midPoint);
//        System.out.println("Area of square with diagonal from " + p1 + " and " + p2 + ": " + p1.squareArea(p2));
//        System.out.println("Perimeter of square with diagonal from " + p1 + " and " + p2 + ": " + p1.squarePerimeter(p2));
//
//        // Line
//        Line l = new Line(p1,p2);
//        l.drawLine();
//        System.out.println("length of a segment: "+ l.length());

        Car volvo = new Car("Volvo","v40",2014, 7000, false);
        System.out.println(volvo);
        volvo.turnOn();
        System.out.println(volvo);
        volvo.playSong("Creep by Radiohead");

        Car [] cars = new Car[3];

        cars[0] = volvo;

        for (Car car: cars){
            System.out.println(car);
        }



    }
}
