package nl.elbertvw.aoc.solution;

import java.nio.CharBuffer;
import java.util.Arrays;
import java.util.stream.Collector;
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
        int minLengthToCheck = (int) CharBuffer.wrap(barcode).chars()
                .filter(it -> it != WILDCARD) // we only want distinct known elements
                .distinct()
                .count();
        if (minLengthToCheck == 0) return 1; // all wildcards

        // Check for minimum length which causes no collisions
        int lengthOfMinimumCode = barcode.length; // pessimistic base assumption
        for (int candidateLength = minLengthToCheck; candidateLength < barcode.length; candidateLength++) {
            if (!intervalCausesCollisions(barcode, candidateLength)) {
                lengthOfMinimumCode = candidateLength;
                break;
            }
        }

        return lengthOfMinimumCode;
    }

    private static boolean intervalCausesCollisions(char[] barcode, int interval) {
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
