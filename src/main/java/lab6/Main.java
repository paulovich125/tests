package lab6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("The line: -3x + 5y - 2 = 0");

        int x1, y1, x2, y2;

        System.out.print("Enter the first end of the segment (x1 y1): ");

        try {
            x1 = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("x1 number is not integer");
            return;
        }

        try {
            y1 = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("y1 number is not integer");
            return;
        }

        System.out.print("Enter the second end of the segment (x2 y2): ");

        try {
            x2 = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("x1 number is not integer");
            return;
        }

        try {
            y2 = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("y1 number is not integer");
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
}
