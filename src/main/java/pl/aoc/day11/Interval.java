package pl.aoc.day11;

public record Interval(long start, long end) {
    public static Interval of(long start, long end) {
        return new Interval(start, end);
    }

    public boolean canMerge(Interval other) {
        long leftEnd = Math.min(end, other.end);
        long rightStart = Math.max(start, other.start);
        return rightStart <= leftEnd || rightStart == leftEnd + 1;
    }

    public Interval merge(Interval other) {
        if (!canMerge(other)) {
            throw new IllegalArgumentException("Nie można połączyć przedziałów: " + this + " i " + other);
        }

        return new Interval(Math.min(start, other.start), Math.max(end, other.end));
    }
}
