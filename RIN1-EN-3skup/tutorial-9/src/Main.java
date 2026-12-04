import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Point p1 = new Point(1,2,"red");
        Point.printCount();
//        System.out.println(p1.x);
        System.out.println(p1.getX());
//        System.out.println(p1.y);

        Point p2 = new Point(3,4, "blue");
//        p2.x = -2;
        p2.setX(-2);
        p2.setX(1231);
//        p2.y = 98;
        p2.setY(-1);
        p2.setY(2222);
//        System.out.println(p2.x);
//        System.out.println(p2.y);
        Point p3 = new Point(5,2);
        Point p4 = new Point(15,12);
        Point p5 = new Point(12);
        Point p6 = new Point();
        Point.printCount();

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);

        p1.drawPoint();
        Point.drawPoint(p1);

        System.out.println("Distance from " + p1 + " to " + p3 + " is: "
                + p1.euclideanDistance(p3));
        System.out.println("Distance from " + p1 + " to " + p3 + " is: "
                + Point.euclideanDistance(p1,p3));
        System.out.println("Distance from " + p1 + " to origin is: "
                + p1.distanceFromOrigin());

        Point midPoint = p1.midpoint(p3);
        System.out.println(p1);
        Point.printCount();

        System.out.println("Area of square defined by diagonal " + p1 + p3 + ": " +
                p1.squareArea(p3));
        System.out.println("Perimeter of square defined by diagonal " + p1 + p3 + ": " +
                p1.squarePerimeter(p3));


        LineSegment l = new LineSegment(p1,p3);
        System.out.println(l);
        System.out.println("length: " + l.length());

        Car mercedes = new Car("Mercedes Benz", "S class", 2020, 60000.99);
        System.out.println(mercedes);
        mercedes.turnOn();
        System.out.println(mercedes);
        mercedes.playSong("Alright by Kendrick Lamar");
        mercedes.turnOff();

        Car [] cars = new Car[2];
        cars[0] = mercedes;

        System.out.println();

        for (Car car : cars) System.out.println(car);

    }
}
