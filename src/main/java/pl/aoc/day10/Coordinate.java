package pl.aoc.day10;

public record Coordinate(int row, int col) {
    public static Coordinate of(int row, int col) {
        return new Coordinate(row, col);
    }
}
