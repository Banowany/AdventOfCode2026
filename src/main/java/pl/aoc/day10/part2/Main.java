package pl.aoc.day10.part2;

import pl.aoc.common.Inputs;
import pl.aoc.day10.Coordinate;
import pl.aoc.day10.Region;
import pl.aoc.day10.RegionIterator;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Main {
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
        var robots = region.findCoordinates('@').stream()
            .sorted(Comparator.comparingInt(Coordinate::col))
            .toList();
        var shelters = region.findCoordinates('S').stream()
            .sorted(Comparator.comparingInt(Coordinate::col))
            .toList();
        Map<Coordinate, Integer> distancesToAssignedShelters = new HashMap<>();
        for (Coordinate shelter : shelters) {
            distancesToAssignedShelters.putAll(distancesFromShelter(region, shelter));
        }
        var maximumAllowedDistance = maximumPossibleMoves(region, robots.size());

        Map<List<Coordinate>, Integer> realDistanceFromStart = new HashMap<>();
        realDistanceFromStart.put(robots, 0);

        var priorityQueue = new PriorityQueue<List<Coordinate>>(
            Comparator.comparingInt(state ->
                realDistanceFromStart.get(state) + distanceToShelters(state, distancesToAssignedShelters)
            )
        );
        priorityQueue.add(robots);

        while (!priorityQueue.isEmpty()) {
            var currentState = priorityQueue.poll();
            var currentDistance = realDistanceFromStart.get(currentState);
            if (allRobotsSheltered(currentState, shelters)) {
                return currentDistance;
            }

            //for left
            var stateAfterMovingLeft = currentState.stream().map(region::moveLeft).toList();
            var distanceAfterMovingLeft = currentDistance + 1;

            var previousDistance = realDistanceFromStart.get(stateAfterMovingLeft);
            if (distanceAfterMovingLeft <= maximumAllowedDistance
                && (previousDistance == null || distanceAfterMovingLeft < previousDistance)) {
                priorityQueue.remove(stateAfterMovingLeft);
                realDistanceFromStart.put(stateAfterMovingLeft, distanceAfterMovingLeft);
                priorityQueue.add(stateAfterMovingLeft);
            }

            //for right
            var stateAfterMovingRight = currentState.stream().map(region::moveRight).toList();
            var distanceAfterMovingRight = currentDistance + 1;

            var previousDistanceRight = realDistanceFromStart.get(stateAfterMovingRight);
            if (distanceAfterMovingRight <= maximumAllowedDistance
                && (previousDistanceRight == null || distanceAfterMovingRight < previousDistanceRight)) {
                priorityQueue.remove(stateAfterMovingRight);
                realDistanceFromStart.put(stateAfterMovingRight, distanceAfterMovingRight);
                priorityQueue.add(stateAfterMovingRight);
            }

            //for up
            var stateAfterMovingUp = currentState.stream().map(region::moveUp).toList();
            var distanceAfterMovingUp = currentDistance + 1;

            var previousDistanceUp = realDistanceFromStart.get(stateAfterMovingUp);
            if (distanceAfterMovingUp <= maximumAllowedDistance
                && (previousDistanceUp == null || distanceAfterMovingUp < previousDistanceUp)) {
                priorityQueue.remove(stateAfterMovingUp);
                realDistanceFromStart.put(stateAfterMovingUp, distanceAfterMovingUp);
                priorityQueue.add(stateAfterMovingUp);
            }

            //for down
            var stateAfterMovingDown = currentState.stream().map(region::moveDown).toList();
            var distanceAfterMovingDown = currentDistance + 1;

            var previousDistanceDown = realDistanceFromStart.get(stateAfterMovingDown);
            if (distanceAfterMovingDown <= maximumAllowedDistance
                && (previousDistanceDown == null || distanceAfterMovingDown < previousDistanceDown)) {
                priorityQueue.remove(stateAfterMovingDown);
                realDistanceFromStart.put(stateAfterMovingDown, distanceAfterMovingDown);
                priorityQueue.add(stateAfterMovingDown);
            }
        }

        throw new IllegalStateException("No reachable 'S'");
    }

    private static int distanceToShelters(
        List<Coordinate> robots,
        Map<Coordinate, Integer> distancesToAssignedShelters
    ) {
        return robots.stream()
            .mapToInt(distancesToAssignedShelters::get)
            .max()
            .orElse(0);
    }

    private static Map<Coordinate, Integer> distancesFromShelter(Region region, Coordinate shelter) {
        var distances = new HashMap<Coordinate, Integer>();
        var queue = new ArrayDeque<Coordinate>();
        distances.put(shelter, 0);
        queue.add(shelter);

        while (!queue.isEmpty()) {
            var current = queue.removeFirst();
            var nextDistance = distances.get(current) + 1;
            for (Coordinate neighbor : region.getNeighbors(current)) {
                if (!distances.containsKey(neighbor)) {
                    distances.put(neighbor, nextDistance);
                    queue.addLast(neighbor);
                }
            }
        }

        return distances;
    }

    private static long maximumPossibleMoves(Region region, int robotCount) {
        var availableCells = region.toString().lines()
            .mapToLong(line -> line.chars().filter(character -> character != '#').count())
            .sum();

        if (availableCells == 0) {
            return 0;
        }

        var possibleStates = 1L;
        for (int i = 0; i < robotCount; i++) {
            if (possibleStates > Long.MAX_VALUE / availableCells) {
                return Long.MAX_VALUE;
            }
            possibleStates *= availableCells;
        }
        return possibleStates - 1;
    }

    private static boolean allRobotsSheltered(List<Coordinate> robots, List<Coordinate> shelters) {
        for (int i = 0; i < robots.size(); i++) {
            if (!robots.get(i).equals(shelters.get(i))) {
                return false;
            }
        }
        return true;
    }
}
