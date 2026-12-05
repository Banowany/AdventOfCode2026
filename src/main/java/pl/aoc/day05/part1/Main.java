package pl.aoc.day05.part1;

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
        for (Button button1 : buttons) {
            for (Button button2 : buttons) {
                for (Button button3 : buttons) {
                    var res = button3.action(button2.action(button1.action(BigInteger.ZERO)));
                    generatedNums.add(res);
                }
            }
        }

        BigInteger sum = generatedNums.stream()
                .reduce(BigInteger.ZERO, BigInteger::add);
        System.out.println(sum);
    }
}
