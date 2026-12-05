package nl.elbertvw.aoc.solution;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day3 {

    private static final char GROUND = '.';

    // TODO refactor this into something which not only works, but also doesn't suck

    public static String solveFirstProblem() {
        List<String> input = loadInput("input/input3");
        List<Rectangle.Double> squares = new ArrayList<>();

        int maxSideLength = input.getFirst().length();

        for (int topY = 0; topY < input.size(); topY++) {
            String line = input.get(topY);
            char[] charArray = line.toCharArray();

            /*
             * Whenever a tree is encountered, we should only check to the right and below. Processing of earlier lines will
             * already have picked up the squares of which this coord would form a bottom left or bottom right corner. And
             * checking earlier x-coords to the left on this same line will already have picked up those squares for which this
             * coordinate forms the top right corner.
             */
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
                    squares.add(new Rectangle.Double(leftX, topY, sideLength, sideLength));
                }
            }
        }

        return "" + squares.size();
    }

    public static String solveSecondProblem() {
        List<String> input = loadInput("input/input3");
        List<Square> squares = new ArrayList<>();

        int inputSize = input.size();
        for (int i = 0; i < inputSize; i++) { // iterate y
            String line = input.get(i);
            char[] charArray = line.toCharArray();

            for (int j = 0; j < inputSize; j++) { // iterate x; first coord to start finding squares with
                char leftChar = charArray[j];
                if (leftChar == GROUND) continue;

                for (int k = i; k < inputSize; k++) { // for this coord, iterate each y
                    char[] checkLineCharArray = input.get(k).toCharArray();
                    int startX = (k == i) ? j + 1 : 0;
                    for (int l = startX; l < inputSize; l++) { // ... and iterate x again, to find coords to compare to
                        char candidate = checkLineCharArray[l];
                        if (candidate == GROUND) continue;

                        // given line from first to second found corners
                        Line2D.Double firstToSecond = new Line2D.Double(j, i, l, k);
                        double baseLineAngle = findLineAngle(firstToSecond);
                        double baseLineLength = findLineLength(firstToSecond);

                        Point2D firstCorner = firstToSecond.getP1();
                        Point2D secondCorner = firstToSecond.getP2();

                        // find third corner
                        Line2D.Double firstToThird = findPerpendicularLine(firstToSecond);
                        Point2D thirdCorner = firstToThird.getP2();
                        if (coordIsOutOfBounds(thirdCorner, inputSize) || coordHasNoTree(thirdCorner, input)) continue;

                        // find fourth corner
                        Point2D fourthCorner = findEndOfLine(thirdCorner, baseLineLength, baseLineAngle);
                        if (coordIsOutOfBounds(fourthCorner, inputSize) || coordHasNoTree(fourthCorner, input)) continue;
                        Square newSquare = new Square(firstCorner, secondCorner, thirdCorner, fourthCorner);
                        if (!isDuplicateSquare(squares, newSquare)) squares.add(newSquare);
                    }
                }
            }
        }

        return "" + squares.size();

    }

    private static Line2D.Double findPerpendicularLine(Line2D.Double line) {
        double length = findLineLength(line);
        double baseAngleRadians = findLineAngle(line);

        // to review. I think I may have inverted this, due to the fact that 0,0 is top left and the y axis increases "downward"
        boolean rotateClockwise = !(baseAngleRadians <= Math.PI / 2 && baseAngleRadians > 0);
        double targetAngleRadians = baseAngleRadians + (rotateClockwise ? Math.PI / 2 : -Math.PI / 2);

        Line2D.Double result = new Line2D.Double(
                line.getP1(),
                findEndOfLine(line.getP1(), length, targetAngleRadians)
        );
        return result;
    }

    private static Point2D.Double findEndOfLine(Point2D startingPoint, double length, double angle) {
        return new Point2D.Double(
                Math.round(startingPoint.getX() + (length * Math.sin(angle))),
                Math.round(startingPoint.getY() + (length * Math.cos(angle)))
        );
    }

    private static double findLineLength(Line2D.Double line) {
        int deltaX = (int) (line.getP2().getX() - line.getP1().getX());
        int deltaY = (int) (line.getP2().getY() - line.getP1().getY());

        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }

    private static double findLineAngle(Line2D.Double line) {
        int deltaX = (int) (line.getP2().getX() - line.getP1().getX());
        int deltaY = (int) (line.getP2().getY() - line.getP1().getY());
        return Math.atan2(deltaX, deltaY);
    }

    private static boolean coordIsOutOfBounds(Point2D point, int limit) {
        return point.getX() < 0 || point.getX() >= limit || point.getY() < 0 || point.getY() >= limit;
    }

    private static boolean coordHasNoTree(Point2D coord, List<String> input) {
        return input.get((int) coord.getY())
                .toCharArray()[(int) coord.getX()] == GROUND;
    }

    private static boolean isDuplicateSquare(List<Square> foundSquares, Square candidate) {
        return foundSquares.stream()
                .anyMatch(square -> square.p1.equals(candidate.p1) && square.p4.equals(candidate.p4));
    }

    private record Square(Point2D p1, Point2D p2, Point2D p3, Point2D p4) {
    }
}
