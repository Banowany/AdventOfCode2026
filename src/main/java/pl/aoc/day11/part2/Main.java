package pl.aoc.day11.part2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import pl.aoc.common.Inputs;
import pl.aoc.day11.Interval;
import pl.aoc.day11.Operation;
import pl.aoc.day11.OperationParser;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day11/input.txt");

        // System.out.printf("Day 11 - Part 1: %d lines loaded.%n", lines.size());

        var operations = new ArrayList<Operation>();

        for (var line : lines) {
            try {
                operations.add(OperationParser.parse(line));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        List<Interval> results = new ArrayList<>();
        results.add(Interval.of(2026, 2026));

        for (var operation : operations.reversed()) {
            List<Interval> tmp = new ArrayList<>();
            for (Interval result : results) {
                tmp.addAll(operation.reverseTo(result));
            }
            tmp.sort(Comparator.comparingLong(Interval::start));

            results = new ArrayList<>();
            for (Interval interval : tmp) {
                if (results.isEmpty()) {
                    results.add(interval);
                    continue;
                }

                var lastIntervalIndex = results.size() - 1;
                if (results.get(lastIntervalIndex).canMerge(interval)) {
                    results.set(lastIntervalIndex, results.get(lastIntervalIndex).merge(interval));
                }
                else {
                    results.add(interval);
                }
            }
        }

        var result = results.stream()
                .mapToLong(interval -> interval.end() - interval.start() + 1)
                .sum();
        System.out.println(result);
    }
}
