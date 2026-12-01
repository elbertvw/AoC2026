package nl.elbertvw.aoc.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class InputLoader {

    public static List<String> loadInput(String path) {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        try (InputStream input = classloader.getResourceAsStream(path)) {
            if (input == null) {
                throw new FileNotFoundException(path);
            }
            return new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))
                    .lines()
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
