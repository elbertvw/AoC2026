package nl.elbertvw.aoc.util;

import java.util.function.Supplier;

public class TimedLogger {

    public static void logTimedResult(String actionName, Supplier<String> action) {
        long startTime = System.nanoTime();
        try {
            String result = action.get();
            System.out.printf("%s result: %s\n", actionName, result);
        } finally {
            long elapsedMicroseconds = (System.nanoTime() - startTime) / 1_000;
            System.out.printf("%s execution time: %d microseconds%n", actionName, elapsedMicroseconds);
        }
    }
}
