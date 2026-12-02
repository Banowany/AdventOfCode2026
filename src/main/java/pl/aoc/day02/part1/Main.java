package pl.aoc.day02.part1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pl.aoc.common.Inputs;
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
        
        var startPosition = 'r';
        var solution = 0;

        for (int i = 0; i < program.length(); i++) {
            solution += waypointDistances.get(new WaypointPair(startPosition, program.charAt(i)));
            startPosition = program.charAt(i);
        }

        System.out.println(solution);
    }
}
