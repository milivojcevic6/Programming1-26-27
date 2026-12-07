public class LineSegment {
    // defined by two points
    // fields - DATA
    private Point start;
    private Point end;

    // constructor

    public LineSegment(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // getters and setters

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

    @Override
    public String toString() {
        return "LineSegment{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }

    // get length of line segment
    public double length(){
        return start.euclideanDist(end);
    }
}
