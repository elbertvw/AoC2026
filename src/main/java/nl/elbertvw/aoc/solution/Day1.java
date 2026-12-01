package nl.elbertvw.aoc.solution;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day1 {

    public static String solveFirstProblem() {
        List<String> input = loadInput("input/input1");

        Map<String, Long> groupedByCount = input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        int result = groupedByCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .mapToInt(Integer::parseInt)
                .reduce(1, (a, b) -> a * b);

        return "" + result;
    }

    public static String solveSecondProblem() {
        List<String> input = loadInput("input/input1");

        Map<String, Long> groupedByCount = input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        int result = groupedByCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .mapToInt(Integer::parseInt)
                .reduce(1, (a, b) -> a * b);

        return "" + result;
    }
}
