package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    public static class Parsed {
        final String numbers;
        final String delimiter;

        public Parsed(String numbers, String delimiter) {
            this.numbers = numbers;
            this.delimiter = delimiter;
        }
    }

    public static int calculate(String input) {
        Parsed p = delimiter_processing(input);
        return sum(p.numbers, p.delimiter);
    }


    static Parsed delimiter_processing(String input) {
    }

    public static int sum(String numbers, String delimiter) {
    }
}
