package pl.aoc.day03.part2;

import java.util.HashSet;
import java.util.Set;

import pl.aoc.common.Inputs;
import pl.aoc.day03.Point;
import pl.aoc.day03.Vector;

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
        var pointCount = pointsAsList.size();
        var totalCombinations = (long) pointCount * (pointCount - 1) * (pointCount - 2) * (pointCount - 3) / 24;
        long completedCombinations = 0;

        // Set<Vector> vectors = new HashSet<>();
        for (int i = 0; i < pointsAsList.size(); i++) {
            for (int j = i+1; j < pointsAsList.size(); j++) {
                for (int k = j+1; k < pointsAsList.size(); k++) {
                    for (int l = k+1; l < pointsAsList.size(); l++) {
                        var first = pointsAsList.get(i);
                        var second = pointsAsList.get(j);
                        var third = pointsAsList.get(k);
                        var fourth = pointsAsList.get(l);

                        var d1 = Vector.of(first, second).length();
                        var d2 = Vector.of(first, third).length();
                        var d3 = Vector.of(first, fourth).length();
                        var d4 = Vector.of(second, third).length();
                        var d5 = Vector.of(second, fourth).length();
                        var d6 = Vector.of(third, fourth).length();

                        var ds = java.util.stream.Stream.of(d1, d2, d3, d4, d5, d6)
                            .sorted()
                            .toArray(Integer[]::new);
                         
                        if (ds[0].equals(ds[1]) 
                            && ds[1].equals(ds[2]) 
                            && ds[2].equals(ds[3])
                            && ds[4].equals(ds[5])
                            && ds[5].equals(2 * ds[0])) {
                            solution += 1;
                        }

                        completedCombinations++;
                        if (completedCombinations % 100 == 0 || completedCombinations == totalCombinations) {
                            System.out.printf("Zrobiono %d z %d%n", completedCombinations, totalCombinations);
                        }
                    }
                }
            }
        }

        System.out.println(solution);
    }
}
