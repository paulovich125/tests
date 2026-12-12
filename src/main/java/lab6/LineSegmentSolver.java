package lab6;

public class LineSegmentSolver {

    public static final Line LINE = new Line(-3, 5, -2);

    // Returns 0 or 1 for the number of common points.
    // Returns 2 when the whole segment lies on the line.
    public static int countCommonPoints(Line line, Segment segment) {
        double f1 = line.valueAt(segment.getP1());
        double f2 = line.valueAt(segment.getP2());
        boolean p1OnLine = f1 == 0;
        boolean p2OnLine = f2 == 0;

        if (p1OnLine && p2OnLine) {
            return segment.isDegenerate() ? 1 : 2;
        }
        if (p1OnLine || p2OnLine) {
            return 1;
        }
        // The ends are on different sides of the line.
        if (f1 * f2 < 0) {
            return 1;
        }
        return 0;
    }

    public static boolean isCommonPointAnEnd(Line line, Segment segment) {
        return line.valueAt(segment.getP1()) == 0 || line.valueAt(segment.getP2()) == 0;
    }

    // The line direction is (b, -a). The segment direction is (dx, dy).
    // They are perpendicular when the dot product is zero.
    public static boolean isPerpendicular(Line line, Segment segment) {
        if (segment.isDegenerate()) {
            return false;
        }
        double dx = segment.getP2().getX() - segment.getP1().getX();
        double dy = segment.getP2().getY() - segment.getP1().getY();
        return line.getB() * dx - line.getA() * dy == 0;
    }

}
