import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        // examples of object
        // Arrays, Strings, Scanner, Random

//        Random rand = new Random();
//        Scanner scan = new Scanner(System.in);
//        String s = new String("asdkba");

        Point p1 = new Point(1, 2, "red");
        Point.printCounter();
//        System.out.println("P1 x: "+ p1.x);
        System.out.println("P1 x: " + p1.getX());
//        System.out.println("P1 y: "+ p1.y);

        Point p2 = new Point(3, 4, "blue");
//        System.out.println("P2 x: "+ p2.x);
//        System.out.println("P2 y: "+ p2.y);

        Point p3 = new Point(5, 6);
        Point p4 = new Point(10, 2);
        Point p5 = new Point(1);
        Point p6 = new Point();
        Point.printCounter();

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);

        System.out.println(p1);
//        System.out.println(p1.x);
//        System.out.println(p1.y);
//        System.out.println(p1.color);
//        p1.x = 12314;
        p1.setX(-12314);
        p1.setX(12314);
//        p1.y = -12;
        p1.setY(-12);
        p1.setY(1212);
        System.out.println(p1);
        p1.drawPoint();
        Point.drawPoint(p1);

        System.out.println("Distance between " + p2 + " and " +
                p3 + ": " + p2.euclideanDist(p3));
        System.out.println("Distance between " + p2 + " and " +
                p3 + ": " + Point.euclideanDist(p3, p2));

        Point midpoint = p2.midpoint(p3);
        System.out.println(midpoint);

        System.out.println("Area of square defined by " + p2 + " and " + p3 + " as diagonal: " +
                p2.squareArea(p3));
        System.out.println("Perimeter of square defined by " + p2 + " and " + p3 + " as diagonal: " +
                p2.squarePerimeter(p3));

        LineSegment l = new LineSegment(p2, p3);
        System.out.println(l);
        System.out.println("length: " + l.length());

        System.out.println();
        Car ferrari = new Car("Ferrari", "812 Superfast", 300000, 2022);
        System.out.println(ferrari);
        ferrari.turnOn();
        System.out.println(ferrari);
        ferrari.turnOff();
        System.out.println(ferrari);
        ferrari.playSong("Wrong by Chris Grey");

        Car [] cars = new Car [3];
        cars[0] = ferrari;

        System.out.println();

        for (Car car : cars){
            System.out.println(car);
        }
    }
}
