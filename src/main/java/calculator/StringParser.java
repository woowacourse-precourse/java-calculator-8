package calculator;

import java.util.ArrayList;
import java.util.List;

public class StringParser {

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final String DEFAULT_DELIMITER_COMMA = ",";
    private static final String DEFAULT_DELIMITER_COLON = ":";

    private final Validator validator;

    public StringParser(Validator validator) {
        this.validator = validator;
    }

    public boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    public String extractCustomDelimiter(String input) {
        if (!hasCustomDelimiter(input)) {
            return null;
        }

        int prefixEnd = CUSTOM_DELIMITER_PREFIX.length();
        int suffixStart = input.indexOf(CUSTOM_DELIMITER_SUFFIX);

        if (suffixStart == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }

        return input.substring(prefixEnd, suffixStart);
    }

    public String removeDelimiterPrefix(String input) {
        if (!hasCustomDelimiter(input)) {
            return input;
        }

        int suffixStart = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (suffixStart == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }

        return input.substring(suffixStart + CUSTOM_DELIMITER_SUFFIX.length());
    }

    public String createDelimiterRegex(String customDelimiter) {
        StringBuilder regex = new StringBuilder();
        regex.append(DEFAULT_DELIMITER_COMMA).append("|").append(DEFAULT_DELIMITER_COLON);

        if (customDelimiter != null && !customDelimiter.isEmpty()) {
            regex.append("|").append(customDelimiter);
        }

        return regex.toString();
    }

    public List<Integer> split(String input) {
        String customDelimiter = null;
        String targetString = input;

        if (hasCustomDelimiter(input)) {
            customDelimiter = extractCustomDelimiter(input);
            targetString = removeDelimiterPrefix(input);
        }

        String delimiterRegex = createDelimiterRegex(customDelimiter);
        String[] tokens = targetString.split(delimiterRegex);

        return parseToNumbers(tokens);
    }

    private List<Integer> parseToNumbers(String[] tokens) {
        List<Integer> numbers = new ArrayList<>();

        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            numbers.add(validator.validateAndParseNumber(token));
        }

        return numbers;
    }
}