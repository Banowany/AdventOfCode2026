package pl.aoc.day07.locations;

import java.util.function.Function;
import java.util.function.Predicate;

public interface Location {
    String name();

    boolean canResolve(Predicate<String> isKnown);

    Point resolve(Function<String, Point> lookup);
}
