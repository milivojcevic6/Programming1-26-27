public class LineSegment {
    // defined by 2 points
    // DATA fields
    private Point start;
    private Point end;

    // contractor
    public LineSegment(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // setters and getters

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

    public double length(){
        return start.euclideanDist(end);
    }
}
