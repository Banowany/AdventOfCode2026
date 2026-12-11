package pl.aoc.day11.part1;

import pl.aoc.common.Inputs;
import pl.aoc.day11.Operation;
import pl.aoc.day11.OperationParser;

import java.util.ArrayList;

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

        var acc = 2026L;
        for (var operation : operations) {
            acc = operation.applyTo(acc);
        }
        System.out.println(acc);
    }
}
