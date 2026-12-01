package pl.aoc.day01.part1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pl.aoc.common.Inputs;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day01/input.txt");
        var ids = lines.stream().map(Integer::valueOf).toList();
        Map<Integer, Integer> idCountMap = new HashMap<>();
        for (var id : ids) {
            idCountMap.put(id, idCountMap.getOrDefault(id, 0) + 1);
        }

        List<Integer> topIds = idCountMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
        
        var product = topIds.stream().reduce(1, (a, b) -> a * b);

        System.out.println(topIds);
        System.out.println(product);
    }
}
