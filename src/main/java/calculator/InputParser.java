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
        int number;

        if (input.isEmpty()) {
            numbers.add(0);
            return numbers;
        }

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
            if (token.isBlank()) {
                throw new IllegalArgumentException("잘못된 입력 형식입니다.");
            }

            try {
                number = Integer.parseInt(token);
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException("숫자 형식이 잘못되었습니다.");
            }

            if (number < 1) {
                throw new IllegalArgumentException("입력된 수가 양수가 아닙니다.");
            }

            numbers.add(number);
        }

        return numbers;
    }

    public String extractCustomDelimiter(String input) {
        int start = CUSTOM_DELIMITER_PREFIX.length();
        int end = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        String customDelimiter = input.substring(start, end);

        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자의 형식이 올바르지 않습니다.");
        }

        return input.substring(start, end);
    }

    public boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX) && input.contains(CUSTOM_DELIMITER_SUFFIX);
    }
}
