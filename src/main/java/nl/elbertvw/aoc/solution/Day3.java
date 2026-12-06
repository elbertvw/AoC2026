package nl.elbertvw.aoc.solution;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

// TODO refactor this into something which not only works, but also doesn't suck

public class Day3 {

    private static final char[][] INPUT = loadInput("input/input3")
            .stream().map(String::toCharArray)
            .toArray(char[][]::new);
    private static final int LEN = INPUT.length;

    private static final char GROUND = '.';

    public static String solveFirstProblem() {
        List<Rectangle.Double> squares = new ArrayList<>();

        for (int topY = 0; topY < LEN; topY++) {
            for (int leftX = 0; leftX < LEN; leftX++) {
                // Top left corner check.
                char leftChar = INPUT[topY][leftX];
                if (leftChar == GROUND) continue;

                // Check to the right of the leftX char.
                for (int rightX = leftX + 1; rightX < LEN; rightX++) {
                    // Top right corner check.
                    char rightChar = INPUT[topY][rightX];
                    if (rightChar == GROUND) continue;

                    int sideLength = rightX - leftX;
                    int bottomY = topY + sideLength;
                    if (bottomY >= LEN) continue;

                    // Bottom left corner check.
                    char bottomLeftChar = INPUT[bottomY][leftX];
                    if (bottomLeftChar == GROUND) continue;

                    // Bottom right corner check.
                    char bottomRightChar = INPUT[bottomY][rightX];
                    if (bottomRightChar == GROUND) continue;

                    // If we've reached this point, all corners of the square contain a tree.
                    squares.add(new Rectangle.Double(leftX, topY, sideLength, sideLength));
                }
            }
        }

        return "" + squares.size();
    }

    public static String solveSecondProblem() {
        List<Square> squares = new ArrayList<>();

        // We need to touch every x and y on every line, so start iterating through the Y-axis, the lines
        for (int currentY = 0; currentY < LEN; currentY++) {

            // Iterate through each x of each line; compare each coord with following coords top-left to bottom-right
            for (int currentX = 0; currentX < LEN; currentX++) {
                char leftChar = INPUT[currentY][currentX];
                if (leftChar == GROUND) continue;

                // Start iterating through all Y-lines following the current coord
                for (int toCheckY = currentY; toCheckY < LEN; toCheckY++) {
                    int toCheckXStart = (toCheckY == currentY) ? currentX + 1 : 0;

                    // ... and for each of those lines, check each x.
                    for (int toCheckX = toCheckXStart; toCheckX < LEN; toCheckX++) {
                        char toCheckChar = INPUT[toCheckY][toCheckX];
                        if (toCheckChar == GROUND) continue;

                        // Given line from first to second found corners, check all corners of the potential square
                        Line2D.Double firstToSecond = new Line2D.Double(currentX, currentY, toCheckX, toCheckY);
                        double baseLineAngle = findLineAngle(firstToSecond);
                        double baseLineLength = findLineLength(firstToSecond);

                        Point2D firstCorner = firstToSecond.getP1();
                        Point2D secondCorner = firstToSecond.getP2();

                        // find third corner
                        Line2D.Double firstToThird = findPerpendicularLine(firstToSecond);
                        Point2D thirdCorner = firstToThird.getP2();
                        if (coordIsOutOfBounds(thirdCorner) || coordHasNoTree(thirdCorner)) continue;

                        // find fourth corner
                        Point2D fourthCorner = findEndOfLine(thirdCorner, baseLineLength, baseLineAngle);
                        if (coordIsOutOfBounds(fourthCorner) || coordHasNoTree(fourthCorner)) continue;

                        // add square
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
        // in any case it could be prettier and better explained
        boolean rotateClockwise = !(baseAngleRadians <= Math.PI / 2 && baseAngleRadians > 0);
        double targetAngleRadians = baseAngleRadians + (rotateClockwise ? Math.PI / 2 : -Math.PI / 2);

        return new Line2D.Double(
                line.getP1(),
                findEndOfLine(line.getP1(), length, targetAngleRadians)
        );
    }

    private static Point2D.Double findEndOfLine(Point2D startingPoint, double length, double angle) {
        return new Point2D.Double(
                Math.round(startingPoint.getX() + (length * Math.sin(angle))),
                Math.round(startingPoint.getY() + (length * Math.cos(angle)))
        );
    }

    private static double findLineLength(Line2D.Double line) {
        double deltaX = line.getP2().getX() - line.getP1().getX();
        double deltaY = line.getP2().getY() - line.getP1().getY();
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }

    private static double findLineAngle(Line2D.Double line) {
        double deltaX = line.getP2().getX() - line.getP1().getX();
        double deltaY = line.getP2().getY() - line.getP1().getY();
        return Math.atan2(deltaX, deltaY);
    }

    private static boolean coordIsOutOfBounds(Point2D point) {
        return point.getX() < 0 || point.getX() >= LEN || point.getY() < 0 || point.getY() >= LEN;
    }

    private static boolean coordHasNoTree(Point2D coord) {
        return INPUT[(int) coord.getY()][(int) coord.getX()] == GROUND;
    }

    private static boolean isDuplicateSquare(List<Square> foundSquares, Square candidate) {
        return foundSquares.stream()
                .anyMatch(square -> square.p1.equals(candidate.p1) && square.p4.equals(candidate.p4));
    }

    private record Square(Point2D p1, Point2D p2, Point2D p3, Point2D p4) {
    }
}
