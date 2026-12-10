package pl.aoc.day10.part2;

import pl.aoc.common.Inputs;
import pl.aoc.day10.Coordinate;
import pl.aoc.day10.Region;
import pl.aoc.day10.RegionIterator;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;

public class Main {
    private record QueueEntry(String state, int moveCount) {
        private static QueueEntry of(String state, int moveCount) {
            return new QueueEntry(state, moveCount);
        }
    }

    public static void main(String[] args) {
        var lines = Inputs.lines("day10/input.txt");

        var regionIterator = new RegionIterator(lines);

        var res = 1L;
        for (Region region : regionIterator) {
            var tmp = countPerRegion(region);
            System.out.println(tmp);
            res *= tmp;
        }

        System.out.println(res);
    }

    private static int countPerRegion(Region region) {
        var robots = region.findCoordinates('@');
        var width = region.width();
        var startState = encode(robots, width);

        var queue = new ArrayDeque<QueueEntry>();
        queue.add(QueueEntry.of(startState, 0));

        var visited = new HashSet<String>();
        visited.add(startState);

        while (!queue.isEmpty()) {
            var entry = queue.removeFirst();
            if (allRobotsSheltered(entry.state(), region, width)) {
                return entry.moveCount();
            }

            var nextStates = List.of(
                applyMove(entry.state(), width, region::moveLeft),
                applyMove(entry.state(), width, region::moveRight),
                applyMove(entry.state(), width, region::moveUp),
                applyMove(entry.state(), width, region::moveDown)
            );

            for (String nextState : nextStates) {
                if (visited.add(nextState)) {
                    queue.add(QueueEntry.of(nextState, entry.moveCount() + 1));
                }
            }
        }

        throw new IllegalStateException("No reachable 'S'");
    }

    private static String encode(List<Coordinate> coordinates, int width) {
        var state = new char[coordinates.size()];
        for (int i = 0; i < coordinates.size(); i++) {
            var coordinate = coordinates.get(i);
            int cell = coordinate.row() * width + coordinate.col();
            if (cell > Character.MAX_VALUE) {
                throw new IllegalArgumentException("Region is too large to encode in a char");
            }
            state[i] = (char) cell;
        }
        return new String(state);
    }

    private static String applyMove(
        String state,
        int width,
        java.util.function.UnaryOperator<Coordinate> move
    ) {
        var nextState = state.toCharArray();
        for (int i = 0; i < state.length(); i++) {
            int cell = state.charAt(i);
            var current = Coordinate.of(cell / width, cell % width);
            var destination = move.apply(current);
            nextState[i] = (char) (destination.row() * width + destination.col());
        }
        return new String(nextState);
    }

    private static boolean allRobotsSheltered(String state, Region region, int width) {
        for (int i = 0; i < state.length(); i++) {
            int cell = state.charAt(i);
            var coordinate = Coordinate.of(cell / width, cell % width);
            if (region.getCharacter(coordinate) != 'S') {
                return false;
            }
        }
        return true;
    }
}
