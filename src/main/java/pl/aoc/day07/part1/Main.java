package pl.aoc.day07.part1;

import java.util.HashMap;
import java.util.Map;

import pl.aoc.common.Inputs;
import pl.aoc.day07.locations.Location;
import pl.aoc.day07.locations.LocationFactory;
import pl.aoc.day07.locations.Point;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day07/input.txt");

        var locations = lines.stream().map(LocationFactory::create).toList();

        Map<String, Point> calculatedLocations = new HashMap<>();
        boolean progress = true;
        while (progress && !calculatedLocations.containsKey("SHOVEL")) {
            progress = false;
            for (Location location : locations) {
                if (!calculatedLocations.containsKey(location.name()) 
                    && location.canResolve(calculatedLocations::containsKey)) {
                    var tmp = location.resolve(calculatedLocations::get);
                    calculatedLocations.put(location.name(), tmp);
                    progress = true;
                }
            }
        }

        System.out.println(calculatedLocations.get("SHOVEL"));
    }
}
