import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        // Objects: Arrays, Strings, Scanner, Random...
        Point p1 = new Point(1,10, "red"); // constructor
        System.out.println("Points created: " + p1.counter); // output should be 1
        // access fields
//        System.out.println("x: " + p1.x);
        System.out.println("x: " + p1.getX());

//        System.out.println("y: " + p1.y);
        p1.drawPoint();
        Point p2 = new Point(4,2); // constructor
        // access fields
//        System.out.println("x: " + p2.x);
//        System.out.println("y: " + p2.y);
        p2.drawPoint();
        // modify fields
//        p2.x = -12312312;
        p2.setX(-12312312);
//        p2.y = 2;
        p2.setY(12312412);
        p2.setY(-12312412);
        p2.drawPoint();
        Point p3 = new Point(7);
        p3.drawPoint();
        Point p4 = new Point();
        System.out.println("Points created: " + p4.counter); // output should be 4
        p4.drawPoint();
        Point.drawPoint(p2);


        System.out.println();
        // try to print object (Point)
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println();
        System.out.println("Distance between p1 and p4: " + p1.euclideanDistance(p4));
        System.out.println("Distance between p1 and p4: " + Point.euclideanDistance(p1,p4));
        System.out.println("Distance between p1 and origin: " + p1.distanceFromOrigin());

        Point midpoint = p1.midpoint(p4);

        System.out.println("Area of square defined by p1 and p4 as diagonal: "+ p1.areaOfSquare(p4));
        System.out.println("Perimeter of square defined by p1 and p4 as diagonal: "+ p1.perimeterOfSquare(p4));

        System.out.println();
        System.out.println();
        System.out.println();
        LineSegment l = new LineSegment(p1,p4);
        System.out.println(l);
        System.out.println("length of l: " + l.length());

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        Phone iPhone = new Phone("Apple","iPhone 15 Pro Max", "Silver", 999);
        System.out.println(iPhone);

        iPhone.turnOn();
        iPhone.playSongOnSpotify("Afterlife by Avenged Sevenfold");
        iPhone.turnOff();

        Phone [] phones = new Phone[2];

        phones[0] = iPhone;

        for (Phone phone :phones){
            System.out.println(phone);
        }

//        Phone phone2 = iPhone;
//        iPhone.setBrand("Samsung");
//
//        System.out.println(phone2); // passing the reference not copying the object
        
    }
}
