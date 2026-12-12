package lab6;

public class Line {
    private final int a;
    private final int b;
    private final int c;

    public Line(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    // If the value is 0, the point is on the line.
    public double valueAt(Point point) {
        return a * point.getX() + b * point.getY() + c;
    }

    @Override
    public String toString() {
        String cPart = (c >= 0 ? "+ " : "- ") + Math.abs(c);
        return a + "x + " + b + "y " + cPart + " = 0";
    }
}
