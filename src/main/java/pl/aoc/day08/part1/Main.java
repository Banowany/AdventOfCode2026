package pl.aoc.day08.part1;

import pl.aoc.common.Inputs;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day08/input.txt");

        String seed = extractSeed(lines.get(0));
        int passwordStart = extractStart(lines.get(1));
        int passwordLength = extractLength(lines.get(2));

        int howManyLettersSimulate = passwordStart + passwordLength;
        List<Integer> letters = new ArrayList<>(howManyLettersSimulate);
        
        letters.add(0);
        for(int i = 1; i <= seed.length(); i++) {
            letters.add(i);
        }

        int step=1;
        int currNumberOfLetters = seed.length();
        while (currNumberOfLetters < howManyLettersSimulate) {
            for(int i=step-1; i>=0; i--) {
                letters.add(letters.get(step + i));
            }
            currNumberOfLetters += step;
            step += 1;
        }

        for(int i = 0; i < passwordLength; i++) {
            var j = letters.get(passwordStart + i);
            System.out.print(seed.charAt(j-1));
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
}
