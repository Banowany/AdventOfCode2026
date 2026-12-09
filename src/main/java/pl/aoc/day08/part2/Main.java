package pl.aoc.day08.part2;

import pl.aoc.common.Inputs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import javax.management.RuntimeErrorException;

public class Main {
    private static Map<Long, Character> cache = new HashMap<>();

    public static void main(String[] args) {
        var lines = Inputs.lines("day08/input.txt");

        String seed = extractSeed(lines.get(0));
        long passwordStart = extractStart(lines.get(1)) + 100000000000000L;
        int passwordLength = extractLength(lines.get(2));

        for (int i = 0; i < seed.length(); i++) {
            cache.put((long) i + 1, seed.charAt(i));
        }

        for(int i = 0; i < passwordLength; i++) {
            long currPosition = passwordStart + i;
            System.out.print(getLetter(currPosition, seed.length()));
        }
    }

    private static String extractSeed(String line) {
        return extractValue(line);
    }

    private static int extractStart(String line) {
        return Integer.parseInt(extractValue(line));
    }

    private static int extractLength(String line) {
        return Integer.parseInt(extractValue(line));
    }

    private static String extractValue(String line) {
        int separator = line.indexOf(':');
        if (separator < 0) {
            throw new IllegalArgumentException("Line has no value: " + line);
        }
        return line.substring(separator + 1).trim();
    }

    private static char getLetter(long position, long seedSize) {
        if (cache.containsKey(position)) {
            return cache.get(position);
        }

        Stack<Long> stack = new Stack<>();
        while (!cache.containsKey(position)) {
            stack.push(position);
            long offset = position - seedSize;
            long round = countRound(offset);
            long lastRound = round - 1;
            long positionInRound = offset - ((lastRound * (lastRound + 1))/2);

            position = (2 * round) - positionInRound;
        }

        char letter = cache.get(position);

        for (Long pos : stack) {
            cache.put(pos, letter);
        }

        return letter;
    }

    private static long countRound(long startPosition) {
        long roundApproximetly = Math.round(Math.sqrt(startPosition));
        while (!isGoodRoundForThatPosition(startPosition, roundApproximetly)) {
            roundApproximetly += 1;
        }
        return roundApproximetly;
    }

    private static boolean isGoodRoundForThatPosition(long position, long round) {
        return (round*round - round) < (2 * position)
            && (round*round + round) >= (2 * position);
    }
}