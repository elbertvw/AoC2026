package nl.elbertvw.aoc.solution;

import java.util.ArrayList;
import java.util.List;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day3 {

    private static final char TREE = '#';
    private static final char GROUND = '.';

    public static String solveFirstProblem() {
        List<String> input = loadInput("input/input3");
        List<Square> squares = new ArrayList<>();

        int maxSideLength = input.getFirst().length();

        for (int y = 0; y < input.size(); y++) {
            squares.addAll(processLine(input, y, maxSideLength));
        }

        return "" + squares.size();
    }

    /*
     * Whenever a tree is encountered, we should only check to the right and below. Processing of earlier lines will
     * already have picked up the squares of which this coord would form a bottom left or bottom right corner. And
     * checking earlier x-coords to the left on this same line will already have picked up those squares for which this
     * coordinate forms the top right corner.
     */
    private static List<Square> processLine(List<String> input, int topY, int maxSideLength) {
        String line = input.get(topY);
        List<Square> squares = new ArrayList<>();
        char[] charArray = line.toCharArray();

        for (int leftX = 0; leftX < maxSideLength; leftX++) {
            // Top left corner check.
            char leftChar = charArray[leftX];
            if (leftChar == GROUND) continue;

            // Check to the right of the leftX char.
            for (int rightX = leftX + 1; rightX < maxSideLength; rightX++) {
                // Top right corner check.
                char rightChar = charArray[rightX];
                if (rightChar == GROUND) continue;

                int sideLength = rightX - leftX;
                int bottomY = topY + sideLength;
                if (bottomY >= maxSideLength) continue;

                // Bottom left corner check.
                char bottomLeftChar = input.get(bottomY).charAt(leftX);
                if (bottomLeftChar == GROUND) continue;

                // Bottom right corner check.
                char bottomRightChar = input.get(bottomY).charAt(rightX);
                if (bottomRightChar == GROUND) continue;

                // If we've reached this point, all corners of the square contain a tree.
                squares.add(new Square(
                        new Coordinate(leftX, topY), new Coordinate(rightX, topY),
                        new Coordinate(leftX, bottomY), new Coordinate(rightX, bottomY)
                ));
            }
        }

        return squares;
    }

    private record Square(Coordinate topLeft, Coordinate topRight, Coordinate bottomLeft, Coordinate bottomRight) { }

    private record Coordinate(int x, int y) { }

    public static String solveSecondProblem() {
        List<String> input = loadInput("input/input3");
        return "";
    }
}
