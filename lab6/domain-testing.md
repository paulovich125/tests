# Domain testing: line and segment

The line is −3x + 5y − 2 = 0. For each end, let f(x, y) = −3x + 5y − 2.
If the signs are different, the line crosses the segment between its ends.
If one value is zero, one end is on the line.
If both values are zero, the segment lies on the line.
If the ends are equal, the segment is a point.
The line and a segment with different ends are perpendicular when 5·dx + 3·dy = 0.

| Class | x1 y1 x2 y2 | Expected result |
|---|---|---|
| Both ends on the line | 1 1 6 4 | Segment lies on the line |
| First end on the line | 1 1 2 2 | One point, endpoint, not perpendicular |
| Second end on the line | 2 2 1 1 | One point, endpoint, not perpendicular |
| End on the line, perpendicular | 1 1 -2 6 | One point, endpoint, perpendicular |
| Interior crossing | 0 0 2 2 | One point, not an endpoint, not perpendicular |
| Interior crossing, perpendicular | 0 0 -3 5 | One point, not an endpoint, perpendicular |
| No crossing | -1 -1 2 0 | No common points |
| Point on the line | 1 1 1 1 | One common point; perpendicularity undefined |
| Point off the line | 0 0 0 0 | No common points |
| Integer boundaries | -2147483648 0 2147483647 0 | One point inside the segment, not perpendicular |

Coordinates entered through `Main` must be 32-bit integers. Negative input
cases are tested at the console input boundary, rather than passed to the
geometry methods:

| Invalid input class | x1 y1 x2 y2 | Expected result |
|---|---|---|
| Fractional x1 | 1.5 1 1 1 | Input rejected |
| Negative fractional y1 | 1 -1.5 1 1 | Input rejected |
| Decimal notation in x2 | 1 1 6.0 4 | Input rejected, even though its numerical value is whole |
| Fractional y2 | 1 1 6 4.5 | Input rejected |
| Above the maximum integer | 2147483648 0 0 0 | Input rejected |
| Below the minimum integer | 0 0 -2147483649 0 | Input rejected |

Currently rejection means that `Scanner.nextInt()` throws
`InputMismatchException`; the program does not display a custom error message.

Values for the parameterized `LineSegmentSolverTest`:

```text
1 1 6 4
1 1 2 2
2 2 1 1
1 1 -2 6
0 0 2 2
0 0 -3 5
-1 -1 2 0
1 1 1 1
0 0 0 0
```
