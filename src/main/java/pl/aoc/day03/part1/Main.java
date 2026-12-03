package pl.aoc.day03.part1;

import java.util.HashSet;
import java.util.Set;

import pl.aoc.common.Inputs;
import pl.aoc.day03.Point;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day03/input.txt");
        
        Set<Point> points = new HashSet<>();

        for (int y = 0; y < lines.size(); y++) {
            for (int x = 0; x < lines.get(y).length(); x++) {
                if (lines.get(y).charAt(x) == '#') {
                    points.add(Point.of(x, y));
                }
            }
        }

        var pointsAsList = points.stream().toList();
        var solution = 0;
        for (int i = 0; i < pointsAsList.size(); i++) {
            for (int j = i+1; j < pointsAsList.size(); j++) {
                var first = pointsAsList.get(i);
                var second = pointsAsList.get(j);

                if (!first.y().equals(second.y())) {
                    continue;
                }

                if (first.x() > second.x()) {
                    var tmp = first;
                    first = second;
                    second = tmp;
                }

                var diff = second.x() - first.x();

                var candidate1 = Point.of(first.x(), first.y() + diff);
                var candidate2 = Point.of(second.x(), second.y() + diff);

                if (points.contains(candidate1) && points.contains(candidate2)) {
                    solution += 1;
                }
            }
        }

        System.out.println(solution);
    }
}
