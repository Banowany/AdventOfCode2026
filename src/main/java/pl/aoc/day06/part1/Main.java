package pl.aoc.day06.part1;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import pl.aoc.common.Inputs;

public class Main {
    private static final int TARGET_COST = 40;

    public static void main(String[] args) {
        var lines = Inputs.lines("day06/input.txt");

        Map<String, Set<String>> connections = new HashMap<>();
        for (String line : lines) {
            var tmp = line.split("-");
            var left = tmp[0];
            var rights = tmp[1].split(",");
            for (String right : rights) {
                connections.computeIfAbsent(left, k -> new HashSet<>()).add(right);
                connections.computeIfAbsent(right, k -> new HashSet<>()).add(left);
            }
        }

        Set<String> corners = connections.entrySet().stream()
                .filter(entry -> entry.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());

        Set<String> lights = new HashSet<>(connections.keySet());
        for (String corner : corners) {
            Set<String> reachedAtCost40 = new HashSet<>();
            Map<String, Integer> cost = new HashMap<>();
            Deque<String> queue = new ArrayDeque<>();
            cost.put(corner, 0);
            queue.add(corner);
            while (!queue.isEmpty()) {
                String current = queue.poll();
                int currentCost = cost.get(current);
                if (currentCost == TARGET_COST) {
                    reachedAtCost40.add(current);
                    continue;
                }
                for (String next : connections.getOrDefault(current, Set.of())) {
                    if (!cost.containsKey(next)) {
                        cost.put(next, currentCost + 1);
                        queue.add(next);
                    }
                }
            }
            lights.retainAll(reachedAtCost40);
            // System.out.println("corner " + corner + ": " + lights);
        }

        System.out.println(lights);
        // System.out.println(corners);
    }
}
