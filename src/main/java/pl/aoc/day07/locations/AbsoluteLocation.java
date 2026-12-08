package pl.aoc.day07.locations;

import java.util.function.Function;
import java.util.function.Predicate;

public record AbsoluteLocation(String name, Point point) implements Location {

    @Override
    public boolean canResolve(Predicate<String> isKnown) {
        return true;
    }

    @Override
    public Point resolve(Function<String, Point> lookup) {
        return point;
    }
}
