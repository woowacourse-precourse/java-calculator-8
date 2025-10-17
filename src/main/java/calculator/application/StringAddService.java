package calculator.application;

import static calculator.common.exception.ExceptionMessage.INVALID_TOKEN;
import static calculator.common.exception.ExceptionMessage.ONLY_DELIMITER_INPUT;

import calculator.domain.Calculator;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringAddService {

    public static final String OR = "|";
    private static final String DEFAULT_DELIMITERS_REGEX = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//(.+?)\\\\n(.*)$");
    private static final String TOKEN_NUMBER_REGEX = "\\d+";
    private static final int CUSTOM_DELIM_GROUP = 1;
    private static final int NUMBERS_PART_GROUP = 2;

    private final Calculator calculator;

    public StringAddService(Calculator calculator) {
        this.calculator = calculator;
    }

    public int add(String input) {
        if (isNullOrEmpty(input)) {
            return 0;
        }
        String normalized = normalize(input);
        String[] tokens = splitTokens(normalized);
        List<Integer> numbers = toIntegers(tokens);
        return calculator.add(numbers);
    }

    private boolean isNullOrEmpty(String s) {
        return s == null || s.isBlank();
    }

    private String normalize(String input) {
        return input.trim();
    }

    private String[] splitTokens(String input) {
        Matcher m = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (m.matches()) {
            String custom = Pattern.quote(m.group(CUSTOM_DELIM_GROUP));
            String numbersPart = m.group(NUMBERS_PART_GROUP);
            return numbersPart.split(custom + OR + DEFAULT_DELIMITERS_REGEX);
        }
        return input.split(DEFAULT_DELIMITERS_REGEX);
    }

    private List<Integer> toIntegers(String[] tokens) {
        List<Integer> numbers = Arrays.stream(tokens)
                .map(String::trim)
                .filter(t -> !t.isEmpty())
                .map(this::parseIntStrict)
                .toList();

        validateHasAtLeastOneNumber(numbers);
        return numbers;
    }

    private int parseIntStrict(String token) {
        if (!token.matches(TOKEN_NUMBER_REGEX)) {
            throw new IllegalArgumentException(INVALID_TOKEN + token);
        }
        return Integer.parseInt(token);
    }

    private void validateHasAtLeastOneNumber(List<Integer> numbers) {
        if (numbers.isEmpty()) {
            throw new IllegalArgumentException(ONLY_DELIMITER_INPUT);
        }
    }
}