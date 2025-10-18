package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private final static List<String> DEFAULT_DELIMITERS = List.of(":", ",");
    private final static String STANDARD_DELIMITER = DEFAULT_DELIMITERS.get(0);

    public List<Integer> parseNumbers(String input) {
        List<Integer> numbers = new ArrayList<>();

        for (String delimiter : DEFAULT_DELIMITERS) {
            input = input.replace(delimiter, STANDARD_DELIMITER);
        }

        String[] tokens = input.split(STANDARD_DELIMITER);

        for (String token : tokens) {
            int number = Integer.parseInt(token);
            numbers.add(number);
        }

        return numbers;
    }
}
