package pl.aoc.day02.part2;

import java.util.HashMap;
import java.util.Map;

import pl.aoc.common.Inputs;
import pl.aoc.day02.WaypointBag;
import pl.aoc.day02.WaypointPair;

public class Main {
    public static void main(String[] args) {
        var program = Inputs.lines("day02/input.txt").get(0);
        
        var pattern = "roygbv";

        Map<WaypointPair, Integer> waypointDistances = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            for (int j = 0; j < pattern.length(); j++) {
                var waypointPair = new WaypointPair(pattern.charAt(i), pattern.charAt(j));
                var distance = i < j ? j - i : j + pattern.length() - i;
                waypointDistances.put(waypointPair, distance);
            }
        }
        
        WaypointBag waypointBag = new WaypointBag(program, waypointDistances);

        var startPosition = 'r';
        var solution = 0;

        while (waypointBag.isNext()) {
            var dest = waypointBag.getNextBestWaypoint(startPosition);
            solution += waypointDistances.get(new WaypointPair(startPosition, dest));
            startPosition = dest;
        }

        System.out.println(solution);
    }
}
