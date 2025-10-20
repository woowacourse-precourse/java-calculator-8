package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Delimiter {

    private static final String DEFAULT_DELIMITERS = ",:";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    private final String pattern;
    private final String calculation;

    public Delimiter(final String input) {
        validateInput(input);

        if (hasCustomDelimiter(input)) {
            validateCustomDelimiter(input);

            this.pattern = parseCustomDelimiter(input);
            this.calculation = parseCustomCalculation(input);
            return;
        }

        this.pattern = getDelimiterPattern();
        this.calculation = input;
    }

    public List<String> parseNumbers() {
        if (calculation.isEmpty()) {
            return List.of();
        }

        final String[] numbers = calculation.split(pattern);
        validateNumbers(numbers);

        return List.of(numbers);
    }

    private void validateInput(final String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력 값이 null 일 수 없습니다.");
        }
    }

    private void validateCustomDelimiter(final String input) {
        final int delimiterStart = CUSTOM_DELIMITER_PREFIX.length();
        final int delimiterEnd = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        final String customDelimiter = input.substring(delimiterStart, delimiterEnd);

        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 빈 값일 수 없습니다.");
        }
    }

    private void validateNumbers(final String[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("계산 할 대상을 찾을 수 없습니다.");
        }

        for (final String number : numbers) {
            if (number.isEmpty()) {
                throw new IllegalArgumentException("구분자가 연속으로 나올 수 없습니다.");
            }
        }
    }

    private boolean hasCustomDelimiter(final String input) {
        final int delimiterStart = input.indexOf(CUSTOM_DELIMITER_PREFIX);
        final int delimiterEnd = input.indexOf(CUSTOM_DELIMITER_SUFFIX);

        return delimiterStart == 0 && (delimiterStart < delimiterEnd);
    }

    private String parseCustomDelimiter(final String input) {
        final String customDelimiter = input.substring(
                CUSTOM_DELIMITER_PREFIX.length(), input.indexOf(CUSTOM_DELIMITER_SUFFIX)
        );

        return Stream.concat(Arrays.stream(DEFAULT_DELIMITERS.split("")), Stream.of(customDelimiter))
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
    }

    private String parseCustomCalculation(final String input) {
        return input.substring(input.indexOf(CUSTOM_DELIMITER_SUFFIX) + 2);
    }

    public String getPattern() {
        return pattern;
    }

    public String getCalculation() {
        return calculation;
    }

    private String getDelimiterPattern() {
        return Arrays.stream(DEFAULT_DELIMITERS.split(""))
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
    }
}
