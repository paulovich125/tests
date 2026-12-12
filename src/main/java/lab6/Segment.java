package lab6;

public class Segment {
    private final Point p1;
    private final Point p2;

    public Segment(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    public boolean isDegenerate() {
        return p1.getX() == p2.getX() && p1.getY() == p2.getY();
    }

    @Override
    public String toString() {
        return "(" + p1.getX() + "; " + p1.getY() + ") - (" + p2.getX() + "; " + p2.getY() + ")";
    }
}
