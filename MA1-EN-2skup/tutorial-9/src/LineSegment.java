public class LineSegment {
    // we need 2 points
    // fields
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

    double length(){
        return start.euclideanDistance(end);
    }
}
