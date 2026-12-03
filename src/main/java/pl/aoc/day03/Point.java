package pl.aoc.day03;

public record Point(Integer x, Integer y) {
    public static Point of(Integer x, Integer y) {
        return new Point(x, y);
    }
}
