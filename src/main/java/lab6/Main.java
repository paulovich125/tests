package lab6;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("The line: -3x + 5y - 2 = 0");

        System.out.print("Enter the first end of the segment (x1 y1): ");

        Integer x1 = readInt(scanner, "x1");
        if (x1 == null) {
            return;
        }
        Integer y1 = readInt(scanner, "y1");
        if (y1 == null) {
            return;
        }

        System.out.print("Enter the second end of the segment (x2 y2): ");

        Integer x2 = readInt(scanner, "x2");
        if (x2 == null) {
            return;
        }
        Integer y2 = readInt(scanner, "y2");
        if (y2 == null) {
            return;
        }

        Segment segment = new Segment(new Point(x1, y1), new Point(x2, y2));
        Line line = LineSegmentSolver.LINE;
        int commonPoints = LineSegmentSolver.countCommonPoints(line, segment);

        if (commonPoints == 2) {
            System.out.println("The segment " + segment + " lies on the line.");
        } else if (commonPoints == 1) {
            System.out.println("The segment " + segment + " has one common point with the line.");
            if (LineSegmentSolver.isCommonPointAnEnd(line, segment)) {
                System.out.println("The common point is an end of the segment.");
            } else {
                System.out.println("The common point is inside the segment.");
            }
            if (segment.isDegenerate()) {
                System.out.println("Perpendicularity is not defined for a point.");
            } else if (LineSegmentSolver.isPerpendicular(line, segment)) {
                System.out.println("The line and the segment are perpendicular.");
            } else {
                System.out.println("The line and the segment are not perpendicular.");
            }
        } else {
            System.out.println("The segment " + segment + " has no common points with the line.");
        }
    }

    private static Integer readInt(Scanner scanner, String name) {
        String token = scanner.next();
        if (token.matches("[+-]?\\d+")) {
            BigInteger value = new BigInteger(token);
            if (value.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0
                    || value.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) < 0) {
                System.out.println(name + " number is out of range");
                return null;
            }
            return value.intValue();
        }
        if (token.matches("[+-]?((\\d+\\.\\d*)|(\\.\\d+)|(\\d+[eE][+-]?\\d+))")) {
            System.out.println(name + " number is not integer");
            return null;
        }
        System.out.println(name + " number contains invalid characters");
        return null;
    }
}
