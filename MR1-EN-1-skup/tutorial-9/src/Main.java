import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        // String, Array, Scanner, Random...
        //int, double, boolean
//        Scanner sc = new Scanner(System.in);
//        Scanner sc1 = new Scanner(System.in);
//        Scanner sc2 = new Scanner(System.in);
//        Random rand = new Random();
//        int [] arr = new int[2];

        //NameOfClass nameOfObject = new constructor(parameters)
        Point p1 = new Point(1,20,"red");
        System.out.println("Points created: "+ p1.counter); // expected output 1
        // access fields
//        System.out.println("x: " + p1.x);
          System.out.println("x: " + p1.getX());
//        System.out.println("y: " + p1.y);

        // modifying fields
//        p1.x = 1000000;
        p1.setX(-1000000);
        p1.setX(2);
//        p1.y = -9;

        // calling a method
        p1.drawYourself(); // we tell point to draw itself
        System.out.println("P2");
        Point p2 = new Point(2,5);
        p2.drawYourself();
        System.out.println("P3");
        Point p3 = new Point(6);
        p3.drawYourself();
        System.out.println("P4");
        Point p4 = new Point();
        p4.drawYourself();
        System.out.println("Points created: "+ p4.counter); // expected output 4
        // static method
        Point.drawPoint(p4);

        //Point.counter++;

        System.out.println();
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Distance from p2 to p4: " + p2.euclideanDist(p4));
        System.out.println("Distance from p2 to p4: " + Point.euclideanDist(p2,p4));
        System.out.println("Distance from p2 to origin: " + p2.distanceFromOrigin());

        Point mid = p2.midpoint(p4);
        mid.drawYourself();

        System.out.println();
        System.out.println();
        System.out.println("Area of square defined by p2 and p4 as diagonal: " + p2.areaOfSquare(p4));
        System.out.println("Perimeter of square defined by p2 and p4 as diagonal: " + p2.perimeterOfSquare(p4));

        System.out.println();
        System.out.println();
        System.out.println();
        LineSegment l = new LineSegment(p2,p4);
        System.out.println(l);
        System.out.println("length: " + l.length());

        System.out.println();
        System.out.println();
        System.out.println();
        SmartBoard vibeBoard = new SmartBoard("Vibe Board S1 Pro", "Blue", 5700, 500, 2026);

        System.out.println(vibeBoard);
        vibeBoard.writeOnBoard("OOP is coool!");
        vibeBoard.playSong("Heat of the moment by Asia");
        vibeBoard.cleanBoard();

    }
}
