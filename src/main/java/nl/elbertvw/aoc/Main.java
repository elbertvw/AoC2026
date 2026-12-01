package nl.elbertvw.aoc;

import nl.elbertvw.aoc.solution.Day1;

import static nl.elbertvw.aoc.util.Timer.timed;

class Main {

    static void main(String[] args) {
        String firstProblemSolution = timed("Day one", Day1::solveFirstProblem);
        IO.println(firstProblemSolution);
    }
}