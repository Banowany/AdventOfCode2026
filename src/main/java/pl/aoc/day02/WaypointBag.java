package pl.aoc.day02;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class WaypointBag {
    private Map<Character,Long> howManyWaypointsLeft;
    private Map<WaypointPair, Integer> waypointDistances;

    public WaypointBag(String program, Map<WaypointPair, Integer> waypointDistances) {
        this.waypointDistances = waypointDistances;
        howManyWaypointsLeft = program.chars().mapToObj(c -> (char) c).collect(
            Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
            )
        );
    }

    public Character getNextBestWaypoint(Character startPosition) {
        Character theBestWaypoint = waypointDistances.entrySet().stream()
            .filter(x -> x.getKey().start() == startPosition)
            .filter(x -> howManyWaypointsLeft.getOrDefault(x.getKey().end(), 0L) > 0)
            .max(Comparator.comparingInt(x -> x.getValue()))
            .map(x -> x.getKey().end()).get();
        
        howManyWaypointsLeft.compute(theBestWaypoint, (k, v) -> v - 1);

        return theBestWaypoint;
    }

    public boolean isNext() {
        return howManyWaypointsLeft.values().stream().reduce(0L, Long::sum) > 0;
    }
}
