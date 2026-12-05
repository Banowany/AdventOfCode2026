package pl.aoc.day04.part2;

import java.util.stream.IntStream;

import pl.aoc.common.Inputs;

public class Main {
    private boolean isPeriodOk(String barcode, Integer periodSize) {
        var isOk = true;
        for (int i = 0; i < periodSize; i++) {
            var offset = i;
            var isOkOne = IntStream.range(0, barcode.length())
                .filter(x -> (x - offset) % periodSize == 0)
                .mapToObj(x -> barcode.charAt(x))
                .filter(c -> c != '?')
                .distinct()
                .count() <= 1;
            isOk = isOk & isOkOne;
        }
        return isOk;
    }
    
    public static void main(String[] args) {
        var lines = Inputs.lines("day04/input.txt");
        var input = String.join("", lines);
        var main = new Main();
        var minValidPeriod = IntStream.rangeClosed(1, input.length())
            .filter(periodLength -> main.isPeriodOk(input, periodLength))
            .findFirst()
            .orElseThrow();
        System.out.println(minValidPeriod);
    }
}
