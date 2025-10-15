package calculator.model;

import java.util.Arrays;

public class StringCalculator {

    private static final String DEFAULT_DELIMITER = ",:";
    private static final String DEFAULT_CUSTOM_DELIMITER = "";
    private static final int MAX_LENGTH_OF_CUSTOM_DELIMITER = 1;
    private static final long MIN_OPERAND = 1;

    private final ExpressionTokenizer expressionTokenizer;

    private String customDelimiters;

    public StringCalculator(ExpressionTokenizer expressionTokenizer, String customDelimiters) {
        this.expressionTokenizer = expressionTokenizer;
        setCustomDelimiters(customDelimiters);
    }

    public long calculate(String expression) {
        String[] operands = expressionTokenizer.getOperands(expression, DEFAULT_DELIMITER + customDelimiters);
        long[] numbers = parseStringsToLongs(operands);
        validateNumbers(numbers);

        try {
            return addAllNumbers(numbers);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("숫자가 너무 큽니다.", e);
        }
    }

    private void setCustomDelimiters(String customDelimiters) {
        if (customDelimiters == null) {
            this.customDelimiters = DEFAULT_CUSTOM_DELIMITER;
            return;
        }

        if (customDelimiters.length() > MAX_LENGTH_OF_CUSTOM_DELIMITER) {
            throw new IllegalArgumentException("커스텀 구분자는 단일 문자만 가능합니다.");
        }

        this.customDelimiters = customDelimiters;
    }

    private long[] parseStringsToLongs(String[] strings) {
        try {
            return Arrays.stream(strings)
                    .mapToLong(Long::parseLong)
                    .toArray();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 올바르지 않습니다.", e);
        }
    }

    private void validateNumbers(long[] numbers) {
        for (long number : numbers) {
            if (number < MIN_OPERAND) {
                throw new IllegalArgumentException("숫자들은 양수여야 합니다.");
            }
        }
    }

    private long addAllNumbers(long[] numbers) {
        long sum = 0;
        for (long number : numbers) {
            sum = Math.addExact(sum, number);
        }
        return sum;
    }
}
