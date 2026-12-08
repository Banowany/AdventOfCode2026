package pl.aoc.day07.locations;

import java.util.function.Function;
import java.util.function.Predicate;

public record OffsetLocation(String name, String base, long dx, long dy) implements Location {

    @Override
    public boolean canResolve(Predicate<String> isKnown) {
        return isKnown.test(base);
    }

    @Override
    public Point resolve(Function<String, Point> lookup) {
        Point origin = lookup.apply(base);
        return new Point(origin.x() + dx, origin.y() + dy);
    }
}
