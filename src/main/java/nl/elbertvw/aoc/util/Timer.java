package nl.elbertvw.aoc.util;

import java.util.function.Supplier;

public class Timer {

    public static <T> T timed(String name, Supplier<T> action) {
        long startTime = System.nanoTime();
        try {
            return action.get();
        } finally {
            long elapsedMicroseconds = (System.nanoTime() - startTime) / 1_000;
            System.out.printf("%s execution took %d microseconds%n", name, elapsedMicroseconds);
        }
    }
}
