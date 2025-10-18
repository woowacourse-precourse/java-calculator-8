package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private final static List<String> DEFAULT_DELIMITERS = List.of(":", ",");
    private final static String STANDARD_DELIMITER = DEFAULT_DELIMITERS.get(0);
    private final static String CUSTOM_DELIMITER_PREFIX = "//";
    private final static String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public List<Integer> parseNumbers(String input) {
        List<Integer> numbers = new ArrayList<>();
        String customDelimiter = null;

        if (hasCustomDelimiter(input)) {
            customDelimiter = extractCustomDelimiter(input);
            input = input.substring(input.indexOf(CUSTOM_DELIMITER_SUFFIX) + CUSTOM_DELIMITER_SUFFIX.length());
        }

        for (String delimiter : DEFAULT_DELIMITERS) {
            input = input.replace(delimiter, STANDARD_DELIMITER);
        }

        if (customDelimiter != null) {
            input = input.replace(customDelimiter, STANDARD_DELIMITER);
        }

        String[] tokens = input.split(STANDARD_DELIMITER);

        for (String token : tokens) {
            int number = Integer.parseInt(token);
            numbers.add(number);
        }

        return numbers;
    }

    public String extractCustomDelimiter(String input) {
        int start = CUSTOM_DELIMITER_PREFIX.length();
        int end = input.indexOf(CUSTOM_DELIMITER_SUFFIX);

        return input.substring(start, end);
    }

    public boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX) && input.contains(CUSTOM_DELIMITER_SUFFIX);
    }
}
