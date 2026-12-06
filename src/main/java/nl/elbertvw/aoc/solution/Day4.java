package nl.elbertvw.aoc.solution;

import java.nio.CharBuffer;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day4 {

    private static final char[][] INPUT = loadInput("input/input4")
            .stream().map(String::toCharArray)
            .toArray(char[][]::new);
    private static final char WILDCARD = '?';

    public static String solveFirstProblem() {
        return "" + Stream.of(INPUT).parallel()
                .map(Day4::findMinimalInstructionLength)
                .mapToInt(Integer::valueOf)
                .sum();
    }

    public static String solveSecondProblem() {
        char[] inputAsSingleBarcode = Arrays.stream(INPUT)
                .map(String::new)
                .collect(Collectors.joining(""))
                .toCharArray();

        return "" + findMinimalInstructionLength(inputAsSingleBarcode);
    }

    private static int findMinimalInstructionLength(char[] barcode) {
        // Nr. of distinct non-wildcard chars is the hypothetical min. length; collisions may mean actual min. is higher
        int hypotheticalMinimumLength = (int) CharBuffer.wrap(barcode).chars()
                .filter(it -> it != WILDCARD) // we only want distinct known elements
                .distinct()
                .count();
        if (hypotheticalMinimumLength == 0) return 1; // all wildcards

        // Check for minimum length which causes no collisions
        int minimalLengthWithoutCollisions = barcode.length; // pessimistic base assumption: no shorter pattern possible
        for (int candidateLength = hypotheticalMinimumLength; candidateLength < barcode.length; candidateLength++) {
            if (!intervalCausesCollision(barcode, candidateLength)) {
                minimalLengthWithoutCollisions = candidateLength;
                break;
            }
        }

        return minimalLengthWithoutCollisions;
    }

    private static boolean intervalCausesCollision(char[] barcode, int interval) {
        for (int i = 0; i < barcode.length; i++) {
            char toCheckAgainst = barcode[i];
            for (int j = i + interval; j < barcode.length; j += interval) {
                char toCheck = barcode[j];
                if (toCheckAgainst == WILDCARD && toCheck != WILDCARD)
                    toCheckAgainst = toCheck;
                if (toCheckAgainst != toCheck && toCheck != WILDCARD)
                    return true;
            }
        }
        return false;
    }
}
