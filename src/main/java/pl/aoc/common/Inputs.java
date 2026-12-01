package pl.aoc.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class Inputs {
    private Inputs() {
    }

    public static List<String> lines(String resourcePath) {
        String path = resourcePath.startsWith("/") ? resourcePath : "/" + resourcePath;
        var stream = Inputs.class.getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalArgumentException("Resource not found: " + resourcePath);
        }

        try (var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read resource: " + resourcePath, e);
        }
    }
}
