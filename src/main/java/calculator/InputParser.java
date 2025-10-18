package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private final static List<String> DEFAULT_DELIMITERS = List.of(":", ",");
    private final static String STANDARD_DELIMITER = DEFAULT_DELIMITERS.get(0);
    private final static String CUSTOM_DELIMITER_PREFIX = "//";
    private final static String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public List<Integer> parseNumbers(String input) {
        String customDelimiter = null;

        if (input.isEmpty()) {
            return List.of();
        }

        if (hasCustomDelimiter(input)) {
            customDelimiter = extractCustomDelimiter(input);
            input = removeCustomDelimiterFormat(input);
        }

        input = integrateDelimiters(input, customDelimiter);

        return convertToNumbers(input);
    }

    private String extractCustomDelimiter(String input) {
        int start = CUSTOM_DELIMITER_PREFIX.length();
        int end = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        String customDelimiter = input.substring(start, end);

        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자의 형식이 올바르지 않습니다.");
        }

        return input.substring(start, end);
    }

    private boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX) && input.contains(CUSTOM_DELIMITER_SUFFIX);
    }

    private String integrateDelimiters(String input, String customDelimiter) {
        for (String delimiter : DEFAULT_DELIMITERS) {
            input = input.replace(delimiter, STANDARD_DELIMITER);
        }

        if (customDelimiter != null) {
            input = input.replace(customDelimiter, STANDARD_DELIMITER);
        }

        return input;
    }

    private List<Integer> convertToNumbers(String input) {
        List<Integer> numbers = new ArrayList<>();
        String[] tokens = input.split(STANDARD_DELIMITER);

        for (String token : tokens) {
            if (token.isBlank()) {
                throw new IllegalArgumentException("잘못된 입력 형식입니다.");
            }
            numbers.add(convertPositiveNumber(token));
        }

        return numbers;
    }

    private int convertPositiveNumber(String number) {
        try {
            int convertedNumber = Integer.parseInt(number);
            if (convertedNumber < 1) {
                throw new IllegalArgumentException("입력된 수가 양수가 아닙니다.");
            }
            return convertedNumber;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("숫자 형식이 잘못되었습니다.");
        }
    }

    private String removeCustomDelimiterFormat(String input) {
        return input.substring(input.indexOf(CUSTOM_DELIMITER_SUFFIX) + CUSTOM_DELIMITER_SUFFIX.length());
    }
}
