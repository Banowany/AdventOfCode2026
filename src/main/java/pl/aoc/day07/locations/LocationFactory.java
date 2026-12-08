package pl.aoc.day07.locations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LocationFactory {
    private static final Pattern ABSOLUTE = Pattern.compile("(\\w+) is at (-?\\d+),(-?\\d+)");
    private static final Pattern OFFSET = Pattern.compile("(\\w+) is ([+-]?\\d+),([+-]?\\d+) from (\\w+)");
    private static final Pattern MIDPOINT = Pattern.compile("(\\w+) is between (\\w+) and (\\w+)");

    private LocationFactory() {
    }

    public static Location create(String line) {
        Matcher m;
        if ((m = ABSOLUTE.matcher(line)).matches()) {
            return new AbsoluteLocation(m.group(1),
                    new Point(Long.parseLong(m.group(2)), Long.parseLong(m.group(3))));
        }
        if ((m = OFFSET.matcher(line)).matches()) {
            return new OffsetLocation(m.group(1), m.group(4),
                    Long.parseLong(m.group(2)), Long.parseLong(m.group(3)));
        }
        if ((m = MIDPOINT.matcher(line)).matches()) {
            return new MidpointLocation(m.group(1), m.group(2), m.group(3));
        }
        throw new IllegalArgumentException("Unknown location template: " + line);
    }
}
