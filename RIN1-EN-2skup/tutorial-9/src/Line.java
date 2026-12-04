public class Line {
    // in 2D
    // we need two points
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    public void drawLine(){
        System.out.println("Drawing line between " + start + " and " + end);
    }

    public double length(){
        // length of line segment
        return start.euclideanDistance(end);
    }
}
