public class Main {
    static void main() {
        // creating an instance (object)
        // from class
//        Point p1 = new Point(10,1, "blue");
//        Point p2 = new Point(2,6, "red");
//        Point p3 = new Point(5,2);
//        Point p4 = new Point(8);
//        Point p5 = new Point();
//
//        System.out.println(p1);
////        System.out.println(p1.x);
////        System.out.println(p1.y);
//        System.out.println("P1 x = " + p1.getX());
//        // change field of an object
////        p2.x = 8.2;
////        p2.y = 2.5;
//        System.out.println(p2);
//        //p2.setX(9.9);
//        System.out.println("P2 x = " + p2.getX());
//        //p2.setX(-1);
//        System.out.println(p2);
////        System.out.println(p2.x);
////        System.out.println(p2.y);
//
//        System.out.println(p3);
////        System.out.println(p3.x);
////        System.out.println(p3.y);
//        System.out.println(p4);
//        System.out.println(p5);
//
//        Point.hi(); // calling static method without creating an object
//
//        System.out.println("Distance from p1 and p2: " + p1.euclideanDistance(p2));
//        //System.out.println("Distance form p1 to origin: " + p1.distanceFromOrigin());
//        Point midPoint = p1.midpoint(p2);
//        System.out.println(midPoint);
////        System.out.println(p1.counter);
////        System.out.println(p5.counter);
////        System.out.println(midPoint.counter);
//        Point.printCount();
//
//        System.out.println("Area of square defined with p1 and p5: " + p1.squareArea(p5));
//        System.out.println("Perimeter of square defined with p1 and p5: " + p1.squarePerimeter(p5));

        Car volvo = new Car(30000, "v40", "Volvo");
        System.out.println(volvo);
        volvo.playSong("Waka Waka by Shakira");
        volvo.drive();

        Car [] cars = new Car[3];
        cars[0] = volvo;

        for (Car c : cars){
            System.out.println(c);
        }
    }
}
