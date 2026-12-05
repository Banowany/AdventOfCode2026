package pl.aoc.day04.part1;

import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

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
    
    private Integer minPeriod(String barcode) {
        Integer periodSize = 1;
        while (isPeriodOk(barcode, periodSize) == false) {
            periodSize += 1;
        }
        return periodSize;
    }
    
    public static void main(String[] args) {
        var lines = Inputs.lines("day04/input.txt");
        var solver = new Main();
        var sum = StreamSupport.stream(lines.spliterator(), true)
            .mapToInt(solver::minPeriod)
            .sum();
        System.out.println(sum);
    }
}
