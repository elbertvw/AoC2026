package nl.elbertvw.aoc;

import nl.elbertvw.aoc.solution.Day1;
import nl.elbertvw.aoc.solution.Day2;

import static nl.elbertvw.aoc.util.TimedLogger.logTimedResult;

class Main {

    static void main(String[] args) {
        // Day one
//        logTimedResult("1.1", Day1::solveFirstProblem);
//        logTimedResult("1.2", Day1::solveSecondProblem);

        // Day two
        logTimedResult("2.1", Day2::solveFirstProblem);
        logTimedResult("2.2", Day2::solveSecondProblem);
    }
}