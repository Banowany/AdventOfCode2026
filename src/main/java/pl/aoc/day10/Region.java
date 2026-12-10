package pl.aoc.day10;

import java.util.ArrayList;
import java.util.List;

public class Region {
    private final List<String> lines;

    public Region(List<String> lines) {
        this.lines = List.copyOf(lines);
    }

    public char getCharacter(Coordinate coordinate) {
        return lines.get(coordinate.row()).charAt(coordinate.col());
    }

    public int width() {
        return lines.get(0).length();
    }

    public Coordinate moveRight(Coordinate current) {
        return move(current, 0, 1);
    }

    public Coordinate moveLeft(Coordinate current) {
        return move(current, 0, -1);
    }

    public Coordinate moveUp(Coordinate current) {
        return move(current, -1, 0);
    }

    public Coordinate moveDown(Coordinate current) {
        return move(current, 1, 0);
    }

    private Coordinate move(Coordinate current, int rowOffset, int colOffset) {
        var destination = Coordinate.of(
            current.row() + rowOffset,
            current.col() + colOffset
        );

        if (!isInside(destination) || getCharacter(destination) == '#') {
            return current;
        }

        return destination;
    }

    private boolean isInside(Coordinate coordinate) {
        return coordinate.row() >= 0
            && coordinate.row() < lines.size()
            && coordinate.col() >= 0
            && coordinate.col() < lines.get(coordinate.row()).length();
    }

    public List<Coordinate> getNeighbors(Coordinate coordinate) {
        var neighbors = new ArrayList<Coordinate>();
        addNeighborIfAvailable(neighbors, coordinate.row(), coordinate.col() - 1);
        addNeighborIfAvailable(neighbors, coordinate.row(), coordinate.col() + 1);
        addNeighborIfAvailable(neighbors, coordinate.row() - 1, coordinate.col());
        addNeighborIfAvailable(neighbors, coordinate.row() + 1, coordinate.col());
        return List.copyOf(neighbors);
    }

    private void addNeighborIfAvailable(List<Coordinate> neighbors, int row, int col) {
        if (row < 0 || row >= lines.size()) {
            return;
        }

        var line = lines.get(row);
        if (col < 0 || col >= line.length() || line.charAt(col) == '#') {
            return;
        }

        neighbors.add(Coordinate.of(row, col));
    }

    public List<Coordinate> findCoordinates(char target) {
        var coordinates = new ArrayList<Coordinate>();
        for (int row = 0; row < lines.size(); row++) {
            var line = lines.get(row);
            for (int col = 0; col < line.length(); col++) {
                if (line.charAt(col) == target) {
                    coordinates.add(Coordinate.of(row, col));
                }
            }
        }
        return List.copyOf(coordinates);
    }

    @Override
    public String toString() {
        return String.join(System.lineSeparator(), lines);
    }
}
