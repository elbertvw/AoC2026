package nl.elbertvw.aoc.solution;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Pattern;

import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day5 {

    // Input to the problem
    private static final String INPUT = loadInput("input/input5").getFirst();

    // Regex to identify buttons
    private static final Pattern BUTTON_REGEX = Pattern.compile("[\\[](.*?)[]]");
    private static final Pattern APPEND_REGEX = Pattern.compile("^([0-9])$");
    private static final Pattern MULTIPLY_REGEX = Pattern.compile("[*]([0-9])");
    private static final Pattern DIVIDE_REGEX = Pattern.compile("/([0-9])");
    private static final Pattern SHIFT_REGEX = Pattern.compile("([0-9])->([0-9])");
    private static final Pattern OCTAL_REGEX = Pattern.compile("oct");
    private static final Pattern BACKSPACE_REGEX = Pattern.compile("bksp");

    // The machine we are working with
    private static final List<Button> BUTTONS = constructButtonsFromInput();
    private static final String INITIAL_DISPLAY = "0";

    public static String solveFirstProblem() {
        Set<String> uniqueResults = new HashSet<>();
        String firstValueDisplayed, secondValueDisplayed, thirdValueDisplayed;

        for (Button firstButton : BUTTONS) {
            firstValueDisplayed = firstButton.press(INITIAL_DISPLAY);
            uniqueResults.add(firstValueDisplayed);
            for (Button secondButton : BUTTONS) {
                secondValueDisplayed = secondButton.press(firstValueDisplayed);
                uniqueResults.add(secondValueDisplayed);
                for (Button thirdButton : BUTTONS) {
                    thirdValueDisplayed = thirdButton.press(secondValueDisplayed);
                    uniqueResults.add(thirdValueDisplayed);
                }
            }
        }

        return "" + uniqueResults.stream()
                .mapToInt(Integer::parseInt)
                .sum();
    }

    public static String solveSecondProblem() {
        return "";
    }

    private static List<Button> constructButtonsFromInput() {
        return BUTTON_REGEX.matcher(INPUT)
                .results()
                .map(match -> Button.fromString(match.group(1)))
                .toList();
    }

    public record Button(Function<String, String> operation) {

        public String press(String displayedString) {
            return this.operation.apply(displayedString);
        }

        public static Button fromString(String input) {
            var append = APPEND_REGEX.matcher(input);
            if (append.matches()) return new Button(append(append.group(1)));

            var multiply = MULTIPLY_REGEX.matcher(input);
            if (multiply.matches()) return new Button(multiply(multiply.group(1)));

            var divide = DIVIDE_REGEX.matcher(input);
            if (divide.matches()) return new Button(divide(divide.group(1)));

            var shift = SHIFT_REGEX.matcher(input);
            if (shift.matches()) return new Button(shift(shift.group(1), shift.group(2)));

            var octal = OCTAL_REGEX.matcher(input);
            if (octal.matches()) return new Button(octal());

            var backspace = BACKSPACE_REGEX.matcher(input);
            if (backspace.matches()) return new Button(backspace());

            throw new IllegalArgumentException("Unknown button: " + input);
        }

        private static Function<String, String> append(String toAppend) {
            return input -> input.equals("0") ? toAppend : input + toAppend;
        }

        private static Function<String, String> multiply(String multiplier) {
            return input -> leadingZeroes(input) + Integer.parseInt(input) * Integer.parseInt(multiplier);
        }

        private static Function<String, String> divide(String divisor) {
            return input -> leadingZeroes(input) + Integer.parseInt(input) / Integer.parseInt(divisor);
        }

        private static Function<String, String> shift(String toReplace, String replacer) {
            return input -> input.replace(toReplace, replacer);
        }

        private static Function<String, String> octal() {
            return input -> leadingZeroes(input) + Integer.toOctalString(Integer.parseInt(input));
        }

        private static Function<String, String> backspace() {
            return input -> input.length() > 1 ? input.substring(0, input.length() - 1) : "0";
        }

        private static String leadingZeroes(String input) {
            int end = 0;
            while (end < input.length() - 1 && input.charAt(end) == '0') {
                end++;
            }
            return input.substring(0, end);
        }
    }
}
