public class LineSegment {
    // in 2D
    // defined by 2 points
    private Point start;
    private Point end;

    public LineSegment(Point start, Point end) {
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
    @Override
    public String toString(){
        return "Line segment between " + start + " and " + end;
    }

    public double length(){
        return start.euclideanDistance(end);
    }
}
