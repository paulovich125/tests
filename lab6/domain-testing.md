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
