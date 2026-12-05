package pl.aoc.day05.part2;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import pl.aoc.common.Inputs;
import pl.aoc.day05.buttons.Button;
import pl.aoc.day05.buttons.ButtonFactory;

public class Main {
    public static void main(String[] args) {
        var input = Inputs.lines("day05/input.txt").get(0);
        List<Button> buttons = Arrays.stream(input.split(" "))
                .map(ButtonFactory::create)
                .toList();
        
        Set<BigInteger> generatedNums = new HashSet<>();
        generatedNums.add(BigInteger.ZERO);
        var limit = BigInteger.valueOf(10000);
        var lastSize = 0;
        var currSize = generatedNums.size();
        do {
            lastSize = currSize;
            Set<BigInteger> newNums = new HashSet<>();
            for (BigInteger generatedNum : generatedNums) {
                for (Button button : buttons) {
                    var res = button.action(generatedNum);
                    if (res.compareTo(limit) < 0) {
                        newNums.add(res);
                    }
                }
            }
            generatedNums.addAll(newNums);
            currSize = generatedNums.size();
        } while (lastSize < currSize);

        BigInteger sum = generatedNums.stream()
                .reduce(BigInteger.ZERO, BigInteger::add);
        System.out.println(sum);
    }
}
