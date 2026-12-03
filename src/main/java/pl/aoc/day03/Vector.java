package pl.aoc.day03;

import java.util.Objects;

public class Vector {
    private Point start;
    private Integer diffX;
    private Integer diffY;

    public Vector(Point start, Point stop) {
        if (start.x() > stop.x() || (start.x() == stop.x() && start.y() > stop.y())) {
            var tmp = start;
            start = stop;
            stop = tmp;
        }
        this.start = start;
        diffX = stop.x() - start.x();
        diffY = stop.y() - start.y();
    }

    public static Vector of(Point start, Point stop) {
        return new Vector(start, stop);
    }

    public Integer length() {
        return diffX*diffX + diffY*diffY;
    }

    public boolean isParallelWith(Vector other) {
        return diffX * other.diffY - diffY * other.diffX == 0;
    }

    public Point getPoint() {
        return start;
    }
}
