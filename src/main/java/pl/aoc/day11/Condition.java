package pl.aoc.day11;

public record Condition(char operator, long value) {
    public boolean applyTo(long acc) {
        if (operator == '<') {
            return acc < value;
        }
        else{
            return acc > value;
        }
    }
}
