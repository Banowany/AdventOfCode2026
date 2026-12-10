package pl.aoc.day10.part1;

import pl.aoc.common.Inputs;
import pl.aoc.day10.Coordinate;
import pl.aoc.day10.Region;
import pl.aoc.day10.RegionIterator;

import java.util.ArrayDeque;
import java.util.HashSet;

public class Main {
    private record QueueEntry(Coordinate coordinate, int distance) {
        private static QueueEntry of(Coordinate coordinate, int distance) {
            return new QueueEntry(coordinate, distance);
        }
    }

    public static void main(String[] args) {
        var lines = Inputs.lines("day10/input.txt");

        var regionIterator = new RegionIterator(lines);

        var res = 1L;
        for (Region region : regionIterator) {
            res *= countPerRegion(region);
        }

        System.out.println(res);
    }

    //I saw that every robot have their own space
    private static int countPerRegion(Region region) {
        var robots = region.findCoordinates('@');

        var res = 0;
        for (Coordinate robot : robots) {
            res += countPerRobot(region, robot);
        }

        return res;
    }

    private static int countPerRobot(Region region, Coordinate robotStart) {
        var queue = new ArrayDeque<QueueEntry>();
        queue.add(QueueEntry.of(robotStart, 0));
        var visited = new HashSet<Coordinate>();
        visited.add(robotStart);

        // var res = -1;
        while (!queue.isEmpty()) {
            var entry = queue.removeFirst();
            if (region.getCharacter(entry.coordinate()) == 'S') {
                return entry.distance();
            }
            var neighbors = region.getNeighbors(entry.coordinate());
            for (Coordinate coordinate : neighbors) {
                if (!visited.contains(coordinate)) {
                    visited.add(coordinate);
                    queue.add(QueueEntry.of(coordinate, entry.distance() + 1));
                }
            }
        }

        throw new IllegalStateException("No reachable 'S' found from robot at " + robotStart);
    }
}
