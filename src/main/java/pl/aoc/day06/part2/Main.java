package pl.aoc.day06.part2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import pl.aoc.common.Inputs;

public class Main {
    public static void main(String[] args) throws IOException {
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

        var highlighted = Set.of("1", "2", "3", "2026");
        var dot = new StringBuilder("graph G {\n");
        dot.append("    node [shape=circle, fixedsize=true, width=0.5, fontsize=10];\n");
        for (String vertex : connections.keySet()) {
            dot.append("    \"").append(vertex).append("\"");
            if (highlighted.contains(vertex)) {
                dot.append(" [style=filled, fillcolor=yellow]");
            }
            dot.append(";\n");
        }
        for (var entry : connections.entrySet()) {
            for (String to : entry.getValue()) {
                if (entry.getKey().compareTo(to) < 0) {
                    dot.append("    \"").append(entry.getKey()).append("\" -- \"").append(to).append("\";\n");
                }
            }
        }
        dot.append("}\n");
        Files.writeString(Path.of("graph.dot"), dot.toString());
    }

}
