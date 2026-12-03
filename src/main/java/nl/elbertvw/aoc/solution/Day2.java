package nl.elbertvw.aoc.solution;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day2 {

    private static final char INITIAL_COLOR = 'r';
    private static final Map<Character, Integer> COLOR_POSITIONS = Map.of(
        'r', 0,
        'o', 1,
        'y', 2,
        'g', 3,
        'b', 4,
        'v', 5
    );

    public static String solveFirstProblem() {
        List<Character> inputAsChars = stringToCharList(loadInput("input/input2").getFirst());
        return solve(inputAsChars);
    }

    public static String solveSecondProblem() {
        List<Character> inputAsChars = stringToCharList(loadInput("input/input2").getFirst());
        List<Character> rearrangedInputAsChars = rearrangeColorWaypoints(countColorOccurrences(inputAsChars));
        return solve(rearrangedInputAsChars);
    }

    private static String solve(List<Character> input) {
        int distanceTravelled = 0;
        char currentColor = INITIAL_COLOR;

        for (char nextColor : input) {
            distanceTravelled += calculateDistance(currentColor, nextColor);
            currentColor = nextColor;
        }

        return String.valueOf(distanceTravelled);
    }

    private static int calculateDistance(char firstColor, char secondColor) {
        int secondMinusFirst = COLOR_POSITIONS.get(secondColor) - COLOR_POSITIONS.get(firstColor);
        boolean secondPrecedesOrEqualsFirst = secondMinusFirst <= 0;
        return secondPrecedesOrEqualsFirst ? COLOR_POSITIONS.size() + secondMinusFirst : secondMinusFirst;
    }

    /* Rearrangement logic */
    private static List<Character> rearrangeColorWaypoints(Map<Character, Integer> colorOccurrenceCounts) {
        StringBuilder rearrangedStringBuilder = new StringBuilder();
        for (char color : new char[]{'r', 'v', 'b', 'g', 'y', 'o'}) { // backwards order to maximize distance
            int count = colorOccurrenceCounts.get(color);
            rearrangedStringBuilder.repeat(String.valueOf(color), count);
        }
        return stringToCharList(rearrangedStringBuilder.toString());
    }

    private static Map<Character, Integer> countColorOccurrences(List<Character> colorWaypoints) {
        Map<Character, Integer> colorOccurrenceCounts = new HashMap<>(COLOR_POSITIONS);
        colorOccurrenceCounts.replaceAll((_, _) -> 0); // initialize counts as 0

        for (char currentColor : colorWaypoints) {
            colorOccurrenceCounts.put(currentColor, colorOccurrenceCounts.get(currentColor) + 1);
        }
        return colorOccurrenceCounts;
    }

    private static List<Character> stringToCharList(String str) {
        return str.chars()
            .mapToObj(c -> (char) c)
            .toList();
    }
}
