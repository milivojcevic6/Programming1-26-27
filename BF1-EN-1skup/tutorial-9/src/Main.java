import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        // create new object from class Point
        //Scanner sc = new Scanner(System.in); // classname nameOfObject = new classname(parameters)
        Point p1 = new Point(1,3, "red");
        System.out.println("Points created: "+ p1.counter); // expected 1
        // access fields
//        System.out.println("x:" + p1.x);
        System.out.println("x: " + p1.getX());
//        System.out.println("y:" + p1.y);

        // modify fields
//        p1.x = -10;
        p1.setX(-10);
        p1.setX(20);
//        p1.y = 1;

        // call a method
        p1.drawPoint();

        // create more points
        Point p2 = new Point(2,5);
        p2.drawPoint();
        Point p3 = new Point(6);
        p3.drawPoint();
        Point p4 = new Point();
        System.out.println("Points created: "+ p4.counter); // expected 4
        System.out.println();
        p4.drawPoint();
        Point.drawPoint(p4);

        System.out.println();
        System.out.println();

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("Distance bewteen p1 and p4: "  + p1.euclideanDist(p4));
        System.out.println("Distance bewteen p1 and p4: "  + Point.euclideanDist(p1,p4));
        System.out.println("Distance bewteen p1 and origin: "  + p1.distanceFromOrigin());


        Point midpoint = p1.midpoint(p4);

        System.out.println();
        System.out.println("Area of square defined by points p1 and p4 as diagonal: " + p1.areaOfSquare(p4));
        System.out.println("Perimeter of square defined by points p1 and p4 as diagonal: " + p1.perimeterOfSquare(p4));


        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        LineSegment l = new LineSegment(p1,p4);
        System.out.println(l);

        System.out.println("Length: " + l.length());

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        Phone iPhone = new Phone("Apple", "iPhone 11 Pro", "Space Black", 799.99, 64);

        System.out.println(iPhone);
        iPhone.turnOn();
        iPhone.playSongOnSpotify("Mosquito Song by Queens of the Stone Age");
        iPhone.turnOff();
    }


}
