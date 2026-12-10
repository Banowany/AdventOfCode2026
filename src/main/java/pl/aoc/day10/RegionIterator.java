package pl.aoc.day10;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class RegionIterator implements Iterable<Region>, Iterator<Region> {
    private final List<String> lines;
    private int index;

    public RegionIterator(List<String> lines) {
        this.lines = List.copyOf(lines);
    }

    @Override
    public boolean hasNext() {
        skipBlankLines();
        return index < lines.size();
    }

    @Override
    public Iterator<Region> iterator() {
        return this;
    }

    @Override
    public Region next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more regions");
        }

        var regionLines = new ArrayList<String>();
        while (index < lines.size() && !lines.get(index).isBlank()) {
            regionLines.add(lines.get(index));
            index++;
        }

        return new Region(regionLines);
    }

    private void skipBlankLines() {
        while (index < lines.size() && lines.get(index).isBlank()) {
            index++;
        }
    }
}
