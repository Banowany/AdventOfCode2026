package pl.aoc.day03.part2;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.IntStream;

import pl.aoc.common.Inputs;
import pl.aoc.day03.Point;
import pl.aoc.day03.Vector;

public class MainParallel {
    private static final int PROGRESS_STEPS = 1_000;

    public static void main(String[] args) {
        var lines = Inputs.lines("day03/input.txt");

        Set<Point> points = new HashSet<>();

        for (int y = 0; y < lines.size(); y++) {
            for (int x = 0; x < lines.get(y).length(); x++) {
                if (lines.get(y).charAt(x) == '#') {
                    points.add(Point.of(x, y));
                }
            }
        }

        var pointsAsList = points.stream().toList();
        var pointCount = pointsAsList.size();
        var totalCombinations = (long) pointCount * (pointCount - 1) * (pointCount - 2) * (pointCount - 3) / 24;
        var solution = new LongAdder();
        var completedCombinations = new AtomicLong();
        var progressLock = new Object();
        var nextStep = new int[] { 1 };
        var nextProgress = new AtomicLong(progressThreshold(totalCombinations, 1));

        System.out.println("Postęp: 0,0%");

        IntStream.range(0, pointCount).parallel().forEach(i -> {
            for (int j = i + 1; j < pointCount; j++) {
                for (int k = j + 1; k < pointCount; k++) {
                    for (int l = k + 1; l < pointCount; l++) {
                        var first = pointsAsList.get(i);
                        var second = pointsAsList.get(j);
                        var third = pointsAsList.get(k);
                        var fourth = pointsAsList.get(l);

                        var d1 = Vector.of(first, second).length();
                        var d2 = Vector.of(first, third).length();
                        var d3 = Vector.of(first, fourth).length();
                        var d4 = Vector.of(second, third).length();
                        var d5 = Vector.of(second, fourth).length();
                        var d6 = Vector.of(third, fourth).length();

                        var ds = java.util.stream.Stream.of(d1, d2, d3, d4, d5, d6)
                            .sorted()
                            .toArray(Integer[]::new);

                        if (ds[0].equals(ds[1])
                            && ds[1].equals(ds[2])
                            && ds[2].equals(ds[3])
                            && ds[4].equals(ds[5])
                            && ds[5].equals(2 * ds[0])) {
                            solution.increment();
                        }

                        var completed = completedCombinations.incrementAndGet();
                        if (completed >= nextProgress.get()) {
                            synchronized (progressLock) {
                                completed = completedCombinations.get();
                                while (nextStep[0] <= PROGRESS_STEPS
                                    && completed >= progressThreshold(totalCombinations, nextStep[0])) {
                                    System.out.printf("Postęp: %d,%d%%%n", nextStep[0] / 10, nextStep[0] % 10);
                                    nextStep[0]++;
                                }
                                nextProgress.set(nextStep[0] <= PROGRESS_STEPS
                                    ? progressThreshold(totalCombinations, nextStep[0])
                                    : Long.MAX_VALUE);
                            }
                        }
                    }
                }
            }
        });

        if (totalCombinations == 0) {
            System.out.println("Postęp: 100,0%");
        }
        System.out.println(solution.sum());
    }

    private static long progressThreshold(long total, int step) {
        return total / PROGRESS_STEPS * step
            + (total % PROGRESS_STEPS * step + PROGRESS_STEPS - 1) / PROGRESS_STEPS;
    }
}
