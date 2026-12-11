package pl.aoc.day11;

import java.util.ArrayList;
import java.util.List;

public record Operation(
        OperationType type,
        long amount,
        Condition condition
) {
    public long applyTo(long acc) {
        if (condition == null || condition.applyTo(acc)) {
            if (type == OperationType.ADD) {
                return acc + amount;
            }
            else {
                return amount - acc;
            }
        }
        else {
            return acc;
        }
    }

    public List<Interval> reverseTo(Interval solutions) {
        Interval executedInputs;
        if (type == OperationType.ADD) {
            executedInputs = Interval.of(solutions.start() - amount, solutions.end() - amount);
        }
        else {
            executedInputs = Interval.of(amount - solutions.end(), amount - solutions.start());
        }

        if (condition == null) {
            return List.of(executedInputs);
        }

        var candidates = new ArrayList<Interval>();
        var threshold = condition.value();

        if (condition.operator() == '<') {
            if (threshold != Long.MIN_VALUE) {
                addIntersection(candidates, executedInputs, Long.MIN_VALUE, threshold - 1);
            }
            addIntersection(candidates, solutions, threshold, Long.MAX_VALUE);
        } else {
            if (threshold != Long.MAX_VALUE) {
                addIntersection(candidates, executedInputs, threshold + 1, Long.MAX_VALUE);
            }
            addIntersection(candidates, solutions, Long.MIN_VALUE, threshold);
        }

        return candidates;
    }

    private static void addIntersection(
            List<Interval> intervals,
            Interval interval,
            long lowerBound,
            long upperBound
    ) {
        var start = Math.max(interval.start(), lowerBound);
        var end = Math.min(interval.end(), upperBound);
        if (start <= end) {
            intervals.add(Interval.of(start, end));
        }
    }
}
