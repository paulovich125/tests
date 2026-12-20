package lab6;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

// Values are from the domain testing table (lab6/domain-testing.md).
public class LineSegmentSolverTest {

    private final Line line = LineSegmentSolver.LINE;

    @DataProvider(name = "positions")
    public Object[][] positions() {
        return new Object[][] {
                // x1, y1, x2, y2, commonPoints, commonPointIsAnEnd, perpendicular
                {1, 1, 6, 4, 2, true, false},    // both ends on the line
                {1, 1, 2, 2, 1, true, false},    // first end on the line
                {2, 2, 1, 1, 1, true, false},    // second end on the line
                {1, 1, -2, 6, 1, true, true},    // an end on the line, perpendicular
                {0, 0, 2, 2, 1, false, false},   // crossing inside the segment
                {0, 0, -3, 5, 1, false, true},   // crossing inside the segment, perpendicular
                {-1, -1, 2, 0, 0, false, false}, // no common points
                {1, 1, 1, 1, 1, true, false},    // equal ends: point on the line
                {0, 0, 0, 0, 0, false, false},   // equal ends: point off the line
        };
    }

    @Test(dataProvider = "positions")
    public void testPosition(int x1, int y1, int x2, int y2, int expectedCommonPoints,
                             boolean expectedEnd, boolean expectedPerpendicular) {
        Segment segment = new Segment(new Point(x1, y1), new Point(x2, y2));
        Assert.assertEquals(LineSegmentSolver.countCommonPoints(line, segment), expectedCommonPoints,
                "Wrong number of common points for " + segment);
        if (expectedCommonPoints == 1) {
            Assert.assertEquals(LineSegmentSolver.isCommonPointAnEnd(line, segment), expectedEnd,
                    "Wrong answer about the end of the segment");
            Assert.assertEquals(LineSegmentSolver.isPerpendicular(line, segment), expectedPerpendicular,
                    "Wrong answer about perpendicularity");
        }
    }

    @DataProvider(name = "lineValues")
    public Object[][] lineValues() {
        return new Object[][] {
                {1, 1, 0.0},     // on the line
                {6, 4, 0.0},     // on the line
                {0, 0, -2.0},
                {2, 2, 2.0},
                {-1, -1, -4.0},
        };
    }

    @Test(dataProvider = "lineValues")
    public void testValueAt(int x, int y, double expected) {
        Assert.assertEquals(line.valueAt(new Point(x, y)), expected);
    }

    @Test
    public void testPointAndSegmentMethods() {
        Point point = new Point(1, 2);
        Segment segment = new Segment(point, new Point(1, 2));
        Assert.assertEquals(point.getX(), 1.0);
        Assert.assertEquals(point.getY(), 2.0);
        Assert.assertEquals(point.toString(), "(1.0; 2.0)");
        Assert.assertSame(segment.getP1(), point);
        Assert.assertEquals(segment.getP2().getX(), 1.0);
        Assert.assertTrue(segment.isDegenerate());
        Assert.assertFalse(new Segment(point, new Point(2, 2)).isDegenerate());
        Assert.assertNotNull(segment.toString());
    }

    @Test
    public void testLineMethods() {
        Assert.assertEquals(line.getA(), -3);
        Assert.assertEquals(line.getB(), 5);
        Assert.assertNotNull(line.toString());
    }

    @Test
    public void testMainWithPointOnLine() {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("1 1 1 1".getBytes()));
            System.setOut(new PrintStream(output));
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        Assert.assertTrue(output.toString().contains("one common point"));
        Assert.assertTrue(output.toString().contains("Perpendicularity is not defined"));
        Assert.assertFalse(output.toString().contains("null"));
    }

    @DataProvider(name = "invalidCoordinates")
    public Object[][] invalidCoordinates() {
        return new Object[][] {
                {"1.5 1 1 1", "x1 number is not integer"},          // fractional x1
                {"1 -1.5 1 1", "y1 number is not integer"},         // fractional y1
                {"1 1 6.0 4", "x2 number is not integer"},          // fractional notation in x2
                {"1 1 6 4.5", "y2 number is not integer"},          // fractional y2
                {"2147483648 0 0 0", "x1 number is out of range"},   // integer above Integer.MAX_VALUE
                {"0 0 -2147483649 0", "x2 number is out of range"},  // integer below Integer.MIN_VALUE
                {"! 0 0 0", "x1 number contains invalid characters"},       // special symbol in x1
                {"1 1 abc 4", "x2 number contains invalid characters"},     // letters in x2
                {"1 1 6 @#$", "y2 number contains invalid characters"},     // special symbols in y2
                {"1 12a 1 1", "y1 number contains invalid characters"},     // digits mixed with a letter in y1
        };
    }

    @Test(dataProvider = "invalidCoordinates")
    public void testMainRejectsInvalidCoordinates(String input, String expectedMessage) {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(output));
            // Main validates the input itself: it reports the bad coordinate
            // ("not integer" vs "out of range" vs "invalid characters") and stops.
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        Assert.assertTrue(output.toString().contains(expectedMessage),
                "Expected output for input " + input + " to contain \"" + expectedMessage
                        + "\", but was: " + output);
        Assert.assertFalse(output.toString().contains("common point"),
                "Invalid input must not produce a result: " + input);
    }

    @Test
    public void testMainAcceptsIntegerBoundaries() {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("-2147483648 0 2147483647 0".getBytes()));
            System.setOut(new PrintStream(output));
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        Assert.assertTrue(output.toString().contains("one common point"));
        Assert.assertTrue(output.toString().contains("inside the segment"));
        Assert.assertTrue(output.toString().contains("not perpendicular"));
    }
}
