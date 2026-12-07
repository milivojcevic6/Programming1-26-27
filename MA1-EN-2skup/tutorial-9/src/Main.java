import javax.sound.sampled.Line;

public class Main {
    static void main(String[] args) {
        Point p1 = new Point(1,7,"red"); // creating of an object of type/class Point
        System.out.println("Objects created: " + p1.counter);
        // access fields
//        System.out.println(p1.x);
//        System.out.println(p1.getX());
//        System.out.println(p1.y);
//        System.out.println(p1.getY());
        // modify fields
        //p1.x = -12;
//        p1.setX(-12);
//        p1.setX(12314);
//        p1.color = "green";
//        p1.y = 10;
//        System.out.println(p1.x);
//        System.out.println(p1.y);
        Point p2 = new Point(1,3);
        Point p3 = new Point(5,8);
        Point p4 = new Point(2,10);
//        System.out.println(p2.x);
//        System.out.println(p2.y);
        Point p5 = new Point(4);
        Point p6= new Point(); // Point(0,0)
        System.out.println("Objects created: " + p6.counter);

//        System.out.println(p6.x);
//        System.out.println(p6.y);

//        p1.drawPoint();
//        p2.drawPoint();
//        p3.drawPoint();
//        p4.drawPoint();
//        p5.drawPoint();
//        p6.drawPoint();
//
//        Point.drawPoint(p1);
//
//        System.out.println(p1);
//        System.out.println(p2);
//        System.out.println(p3);
//        System.out.println(p4);
//        System.out.println(p5);

        // print class.getName() + "@" + some hash value for memory
        // default toString method in Object class

        System.out.println("Distance from p1 to p2: " + p1.euclideanDistance(p2));
        System.out.println("Distance from p1 to p2: " + Point.euclideanDistance(p1,p2));
        System.out.println("Distance from p1 to origin: " + p1.distanceFromOrigin());

        System.out.println("Area of square defined by p1 and p2 as diagonal: " +
                p1.areaOfSquare(p2));
        System.out.println("Perimeter of square defined by p1 and p2 as diagonal: " +
                p1.perimeterOfSquare(p2));


        // line segments
        LineSegment l = new LineSegment(p1,p2);
        System.out.println(l);
        System.out.println("length of segment: " + l.length());


        // try to pring points

        Point [] points = new Point[6];
        points[0]  = p1;
        points[1]  = p2;
        points[2]  = p3;
        points[3]  = p4;
        points[4]  = p5;
        points[5]  = p6;

        for (int i = 10; i >= 0; i--) {
            for (int j = 0; j <= 10; j++) {
                for (Point p : points){
                    if(p.getY() == i && p.getX() == j) {
//                        System.out.print(".");
                        p.dot();
                    }else{
                        System.out.print(" ");
                    }
                }
            }
            // go to new line
            System.out.println();
        }


        Car mercedes = new Car("Marcedes Benz", 500, 100000,"S550");

        System.out.println(mercedes);
        mercedes.turnOn();
        mercedes.playSong("Bandit by Juice");
        mercedes.turnOff();


    }

}
