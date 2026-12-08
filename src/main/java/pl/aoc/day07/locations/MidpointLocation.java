package pl.aoc.day07.locations;

import java.util.function.Function;
import java.util.function.Predicate;

public record MidpointLocation(String name, String first, String second) implements Location {

    @Override
    public boolean canResolve(Predicate<String> isKnown) {
        return isKnown.test(first) && isKnown.test(second);
    }

    @Override
    public Point resolve(Function<String, Point> lookup) {
        Point a = lookup.apply(first);
        Point b = lookup.apply(second);
        return new Point((a.x() + b.x()) / 2, (a.y() + b.y()) / 2);
    }
}
